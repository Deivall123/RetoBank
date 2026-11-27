package com.qvision.parabank.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class ParaBankUi {
    public static final Target LOGIN_USERNAME = Target.the("usuario del formulario de inicio de sesión")
            .locatedBy("#loginPanel input[name='username']");
    public static final Target LOGIN_PASSWORD = Target.the("contraseña del formulario de inicio de sesión")
            .locatedBy("#loginPanel input[name='password']");
    public static final Target LOGIN_BUTTON = Target.the("botón Log In")
            .locatedBy("#loginPanel input[type='submit']");
    public static final Target REGISTER_LINK = Target.the("enlace Register")
            .locatedBy("#loginPanel a[href*='register.htm']");
    public static final Target FIRST_NAME = Target.the("campo nombre")
            .locatedBy("#customer\\.firstName");
    public static final Target LAST_NAME = Target.the("campo apellido")
            .locatedBy("#customer\\.lastName");
    public static final Target STREET = Target.the("campo dirección")
            .locatedBy("#customer\\.address\\.street");
    public static final Target CITY = Target.the("campo ciudad")
            .locatedBy("#customer\\.address\\.city");
    public static final Target STATE = Target.the("campo estado")
            .locatedBy("#customer\\.address\\.state");
    public static final Target ZIP_CODE = Target.the("campo código postal")
            .locatedBy("#customer\\.address\\.zipCode");
    public static final Target PHONE = Target.the("campo teléfono")
            .locatedBy("#customer\\.phoneNumber");
    public static final Target SSN = Target.the("campo SSN")
            .locatedBy("#customer\\.ssn");
    public static final Target USERNAME = Target.the("campo usuario")
            .locatedBy("#customer\\.username");
    public static final Target PASSWORD = Target.the("campo contraseña")
            .locatedBy("#customer\\.password");
    public static final Target CONFIRM_PASSWORD = Target.the("campo confirmar contraseña")
            .locatedBy("#repeatedPassword");
    public static final Target REGISTER_BUTTON = Target.the("botón Register")
            .locatedBy("#customerForm input[type='submit']");
    public static final Target REGISTRATION_MESSAGE = Target.the("mensaje de registro")
            .locatedBy("#rightPanel p");
    public static final Target REGISTERED_WELCOME = Target.the("bienvenida del cliente registrado")
            .locatedBy("#rightPanel h1.title");
    public static final Target LOGGED_IN_WELCOME = Target.the("identidad del cliente autenticado")
            .locatedBy("#leftPanel p");
    public static final Target ACCOUNT_OVERVIEW = Target.the("tabla de cuentas")
            .locatedBy("#accountTable");
    public static final Target ACCOUNT_OVERVIEW_LINK = Target.the("enlace Accounts Overview")
            .locatedBy("#leftPanel a[href*='overview.htm']");
    public static final Target ACCOUNT_LINKS = Target.the("números de cuenta")
            .locatedBy("#accountTable tbody tr td:first-child a");
    public static final Target FIRST_ACCOUNT_LINK = Target.the("primera cuenta")
            .locatedBy("#accountTable tbody tr:first-child td:first-child a");
    public static final Target FIRST_ACCOUNT_BALANCE = Target.the("saldo de la primera cuenta")
            .locatedBy("#accountTable tbody tr:first-child td:nth-child(2)");
    public static final Target SECOND_ACCOUNT_BALANCE = Target.the("saldo de la segunda cuenta")
            .locatedBy("#accountTable tbody tr:nth-child(2) td:nth-child(2)");
    public static final Target OPEN_ACCOUNT_LINK = Target.the("enlace Open New Account")
            .locatedBy("#leftPanel a[href*='openaccount.htm']");
    public static final Target ACCOUNT_TYPE = Target.the("tipo de cuenta")
            .locatedBy("#type");
    public static final Target FROM_ACCOUNT = Target.the("cuenta de origen")
            .locatedBy("#fromAccountId");
    public static final Target OPEN_ACCOUNT_BUTTON = Target.the("botón Open New Account")
            .locatedBy("#openAccountForm input[type='submit']");
    public static final Target NEW_ACCOUNT_LINK = Target.the("nueva cuenta creada")
            .locatedBy("#newAccountId");
    public static final Target ACCOUNT_DETAILS_BALANCE = Target.the("saldo de la cuenta")
            .locatedBy("#balance");
    public static final Target TRANSFER_LINK = Target.the("enlace Transfer Funds")
            .locatedBy("#leftPanel a[href*='transfer.htm']");
    public static final Target TRANSFER_AMOUNT = Target.the("monto de transferencia")
            .locatedBy("#amount");
    public static final Target TO_ACCOUNT = Target.the("cuenta destino")
            .locatedBy("#toAccountId");
    public static final Target TRANSFER_BUTTON = Target.the("botón Transfer")
            .locatedBy("#transferForm input[type='submit']");
    public static final Target TRANSFER_RESULT = Target.the("resultado de transferencia")
            .locatedBy("#showResult");
    public static final Target BILL_PAY_LINK = Target.the("enlace Bill Pay")
            .locatedBy("#leftPanel a[href*='billpay.htm']");
    public static final Target PAYEE_NAME = Target.the("nombre del beneficiario")
            .locatedBy("input[name='payee.name']");
    public static final Target PAYEE_STREET = Target.the("dirección del beneficiario")
            .locatedBy("input[name='payee.address.street']");
    public static final Target PAYEE_CITY = Target.the("ciudad del beneficiario")
            .locatedBy("input[name='payee.address.city']");
    public static final Target PAYEE_STATE = Target.the("estado del beneficiario")
            .locatedBy("input[name='payee.address.state']");
    public static final Target PAYEE_ZIP = Target.the("código postal del beneficiario")
            .locatedBy("input[name='payee.address.zipCode']");
    public static final Target PAYEE_PHONE = Target.the("teléfono del beneficiario")
            .locatedBy("input[name='payee.phoneNumber']");
    public static final Target PAYEE_ACCOUNT = Target.the("cuenta del beneficiario")
            .locatedBy("input[name='payee.accountNumber']");
    public static final Target PAYEE_ACCOUNT_CONFIRM = Target.the("confirmación de cuenta del beneficiario")
            .locatedBy("input[name='verifyAccount']");
    public static final Target BILL_AMOUNT = Target.the("monto del pago")
            .locatedBy("input[name='amount']");
    public static final Target BILL_PAY_BUTTON = Target.the("botón Send Payment")
            .locatedBy("#billpayForm input[type='submit']");
    public static final Target BILL_PAY_RESULT = Target.the("resultado del pago")
            .locatedBy("#billpayResult");
    public static final Target FIND_TRANSACTIONS_LINK = Target.the("enlace Find Transactions")
            .locatedBy("#leftPanel a[href*='findtrans.htm']");
    public static final Target FIND_AMOUNT = Target.the("campo de búsqueda por monto")
            .locatedBy("#amount");
    public static final Target FIND_BUTTON = Target.the("botón Find Transactions")
            .locatedBy("#findByAmount");
    public static final Target TRANSACTION_RESULTS = Target.the("resultados de transacciones")
            .locatedBy("#transactionTable");
    public static final Target REQUEST_LOAN_LINK = Target.the("enlace Request Loan")
            .locatedBy("#leftPanel a[href*='requestloan.htm']");
    public static final Target LOAN_AMOUNT = Target.the("monto solicitado")
            .locatedBy("#amount");
    public static final Target LOAN_DOWN_PAYMENT = Target.the("pago inicial")
            .locatedBy("#downPayment");
    public static final Target LOAN_BUTTON = Target.the("botón Apply Now")
            .locatedBy("#requestLoanForm input[type='submit']");
    public static final Target LOAN_RESULT = Target.the("resultado de solicitud de préstamo")
            .locatedBy("#loanRequestApproved, #loanRequestDenied");

    private ParaBankUi() {
    }

    public static Target accountBalance(String accountNumber) {
        return Target.the("saldo de la cuenta " + accountNumber)
                .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='"
                        + accountNumber + "']]/td[2]");
    }
}
