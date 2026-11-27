# language: es
Característica: Operaciones bancarias en ParaBank
  Como cliente de ParaBank
  Quiero administrar mis cuentas y pagos
  Para comprobar que las operaciones se reflejan correctamente

  @registro
  Escenario: 1 - Registrar un usuario único
    Dado que un cliente nuevo está registrado
    Entonces el usuario queda identificado en su sesión

  Escenario: 2 - Abrir una cuenta de ahorros y validar los saldos
    Dado que inicio sesión con el cliente registrado
    Cuando abre una cuenta de ahorros con depósito inicial de 100.00
    Entonces el saldo de origen disminuye y el saldo de destino aumenta por 100.00

  Escenario: 3 - Transferir dinero y verificar ambos saldos
    Dado que inicio sesión con el cliente registrado
    Cuando transfiere 50.00 desde su cuenta inicial a su cuenta de ahorros
    Entonces los saldos reflejan la transferencia de 50.00

  Escenario: 4 - Pagar una factura y buscar la transacción por monto
    Dado que inicio sesión con el cliente registrado
    Cuando paga una factura por 25.00
    Entonces el saldo de la cuenta pagadora disminuye por 25.00
    Y encuentra la transacción por el monto 25.00

  Escenario: 5 - Rechazar una solicitud de préstamo que excede la capacidad
    Dado que inicio sesión con el cliente registrado
    Cuando solicita un préstamo de 100000.00 con pago inicial de 1.00
    Entonces la solicitud de préstamo es rechazada
