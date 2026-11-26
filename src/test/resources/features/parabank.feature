# language: es
Característica: Operaciones bancarias en ParaBank
  Como cliente de ParaBank
  Quiero administrar mis cuentas y pagos
  Para comprobar que las operaciones se reflejan correctamente

  Antecedentes:
    Dado que un cliente nuevo está registrado

  @registro
  Escenario: Registrar un usuario único
    Entonces el usuario queda identificado en su sesión

  Escenario: Abrir una cuenta de ahorros y validar los saldos de origen y destino
    Cuando abre una cuenta de ahorros con depósito inicial de 100.00
    Entonces el saldo de origen disminuye y el saldo de destino aumenta por 100.00

  Escenario: Transferir dinero y verificar ambos saldos
    Cuando transfiere 50.00 desde su cuenta de cheques a una cuenta de ahorros
    Entonces los saldos reflejan la transferencia de 50.00

  Escenario: Pagar una factura y buscar la transacción por monto
    Cuando paga una factura por 25.00
    Entonces el saldo de la cuenta pagadora disminuye por 25.00
    Y encuentra la transacción por el monto 25.00

  Escenario: Rechazar una solicitud de préstamo que excede la capacidad del cliente
    Cuando solicita un préstamo de 100000.00 con pago inicial de 1.00
    Entonces la solicitud de préstamo es rechazada
