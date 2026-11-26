# language: es
Característica: Registro de clientes en ParaBank
  Como usuario nuevo de ParaBank
  Quiero registrarme con datos únicos
  Para iniciar una sesión bancaria identificable

  @registro
  Escenario: Registrar un usuario único
    Dado que un cliente nuevo está registrado
    Entonces el usuario queda identificado en su sesión
