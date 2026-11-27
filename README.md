# Automatización de ParaBank con Serenity BDD

Proyecto de pruebas end-to-end con **Java 17, Maven, Serenity BDD, Screenplay,
Selenium WebDriver y Cucumber/Gherkin**. Los escenarios cubren registro único,
apertura de ahorros, transferencias, pago y búsqueda de facturas, y rechazo de
solicitud de préstamo.

## Requisitos

- JDK 17 o superior y `JAVA_HOME` configurado.
- Maven 3.8 o superior.
- Google Chrome instalado (el driver se administra mediante Selenium Manager).
- Acceso de red al sitio ParaBank usado en pruebas.

## Abrir en IntelliJ IDEA

1. Abra la carpeta raíz del proyecto en IntelliJ IDEA.
2. Seleccione el JDK 17+ como Project SDK y recargue el proyecto Maven.
3. Ejecute `mvn clean verify` desde la ventana Maven o desde la terminal integrada.
4. Para ejecutar la suite desde IntelliJ, ejecute `ParaBankTestSuite` como una
   configuración JUnit.

Para validar solamente el flujo de registro, ejecute
`mvn '-Dcucumber.filter.tags=@registro' test`.

Los cinco escenarios están intencionalmente ordenados y comparten el mismo
cliente: el escenario 1 lo registra una sola vez; los escenarios 2–5 inician
sesión con ese usuario y contraseña. Cada login cierra una sesión previa y
verifica la identidad mostrada antes de continuar. El contexto de ejecución conserva los
datos entre los actores nuevos que Serenity crea para cada escenario, incluido
el número de cuenta inicial cuando ParaBank lo asigna y el número de la cuenta
de ahorros creada en el escenario 2. Ejecute la suite completa, en orden y sin
paralelizar escenarios; los escenarios 2–5 dependen de los anteriores y no se
deben lanzar individualmente.

El sitio de ParaBank es un entorno público de demostración, por lo que su
disponibilidad y provisión de cuentas dependen del servicio externo. En la
ejecución de referencia el registro fue exitoso, pero ParaBank no asignó una
cuenta de origen al cliente nuevo; en ese caso las operaciones que requieren
fondos fallan con un mensaje explícito de precondición. Use un entorno ParaBank
que aprovisione cuentas al registrar clientes para ejecutar la suite completa.

### Alternativa local con Docker

Si Docker está instalado, puede levantar la imagen oficial de ParaBank para
ejecutar contra un servicio local:

```powershell
docker run -d --name parabank -p 8080:8080 parasoft/parabank
$env:PARABANK_BASE_URL = "http://localhost:8080/parabank"
mvn clean verify
```

Espere a que ParaBank responda en `http://localhost:8080/parabank` antes de
ejecutar Maven. Esta alternativa aísla los datos del sitio público, pero el
aprovisionamiento de una cuenta inicial sigue dependiendo de la configuración
del servicio. Al terminar, puede detener y eliminar el contenedor con
`docker stop parabank` y `docker rm parabank`.

## Configuración

La URL predeterminada es `https://parabank.parasoft.com/parabank`. Para apuntar a
otro entorno, use la variable de entorno `PARABANK_BASE_URL` o la propiedad Maven
`-Dparabank.base.url`; la variable de entorno tiene prioridad:

```powershell
$env:PARABANK_BASE_URL = "https://mi-entorno/parabank"
mvn clean verify
```

También puede pasar la propiedad Maven (en PowerShell, entre comillas):
`mvn '-Dparabank.base.url=https://mi-entorno/parabank' clean verify`.
El navegador predeterminado es Chrome; las esperas del proyecto son explícitas.

Para registrar el cliente con credenciales específicas, configure `PARABANK_USERNAME`
y `PARABANK_PASSWORD` como variables de entorno en la configuración de ejecución
de IntelliJ. Ambas son obligatorias; si falta alguna, el escenario 1 se detiene
antes de abrir el navegador para evitar usar credenciales generadas distintas.
Si ParaBank indica que el username ya existe, el escenario 1 inicia sesión con
esas credenciales en vez de intentar registrarlo de nuevo. No escriba la
contraseña en el código ni la confirme en Git.

## Estructura

```text
src/test/java/com/qvision/parabank/
  config/          Configuración de URL
  context/         Datos del cliente compartidos durante la ejecución secuencial
  data/            Datos únicos de cliente
  interactions/    Interacciones reutilizables para formularios
  questions/       Consultas de texto y saldo
  runners/         Suite Cucumber/Serenity
  steps/           Glue de los escenarios
  tasks/           Tareas Screenplay, incluido login con el cliente registrado
  ui/              Targets y localizadores de ParaBank
src/test/resources/features/
  parabank.feature  Cinco escenarios secuenciales con un cliente compartido
```

Cada escenario inicia un actor nuevo, por lo que `SharedCustomerContext` conserva
los datos de registro a nivel de ejecución y `LoginExistingCustomer` los restaura
en la memoria del actor (`remember`/`recall`) al comenzar los escenarios 2–5. Todos
los cálculos de saldos usan `BigDecimal`; la automatización no utiliza pausas
fijas. Si el resumen contiene una cuenta inicial, su número se conserva como
`initialAccountNumber`; si no hay ninguna, el registro sigue siendo válido y las
operaciones que la necesitan informan la precondición faltante.

## Reporte

Al finalizar `mvn clean verify`, el reporte agregado se genera en
`target/site/serenity/index.html`. Abra ese archivo en un navegador para revisar
el resultado de los escenarios, los pasos y la evidencia capturada.
