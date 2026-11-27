package com.qvision.parabank.steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.qvision.parabank.questions.AccountBalance;
import com.qvision.parabank.questions.DisplayedText;
import com.qvision.parabank.context.SharedCustomerContext;
import com.qvision.parabank.tasks.CreateSavingsAccount;
import com.qvision.parabank.tasks.FindTransactionByAmount;
import com.qvision.parabank.tasks.LoginExistingCustomer;
import com.qvision.parabank.tasks.PayBill;
import com.qvision.parabank.tasks.RegisterNewCustomer;
import com.qvision.parabank.tasks.RequestLoan;
import com.qvision.parabank.tasks.TransferFunds;
import com.qvision.parabank.ui.ParaBankUi;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import java.math.BigDecimal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ParaBankSteps {
    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Cliente");
    }

    @After
    public void drawTheCurtain() {
        OnStage.drawTheCurtain();
    }

    @Dado("que un cliente nuevo está registrado")
    public void registerNewCustomer() {
        SharedCustomerContext.clear();
        actor().attemptsTo(RegisterNewCustomer.withUniqueOrConfiguredData());
    }

    @Dado("que inicio sesión con el cliente registrado")
    public void loginWithRegisteredCustomer() {
        actor().attemptsTo(LoginExistingCustomer.withRegisteredCustomer());
    }

    @Entonces("el usuario queda identificado en su sesión")
    public void customerIsIdentified() {
        String username = actor().recall("username");
        assertEquals("El actor debe conservar el usuario registrado",
                SharedCustomerContext.customer().username(), username);
        assertTrue("El cliente debe quedar en el resumen de cuentas",
                ParaBankUi.ACCOUNT_OVERVIEW.resolveFor(actor()).isVisible());
    }

    @Cuando("abre una cuenta de ahorros con depósito inicial de {word}")
    public void openSavingsAccount(String amount) {
        actor().attemptsTo(CreateSavingsAccount.withOpeningDeposit(new BigDecimal(amount)));
    }

    @Entonces("el saldo de origen disminuye y el saldo de destino aumenta por {word}")
    public void savingsBalancesAreUpdated(String amount) {
        BigDecimal deposit = new BigDecimal(amount);
        BigDecimal sourceBefore = actor().recall("sourceBalanceBefore");
        BigDecimal sourceAfter = actor().recall("sourceBalanceAfter");
        BigDecimal destinationBefore = actor().recall("destinationBalanceBefore");
        BigDecimal destinationAfter = actor().recall("destinationBalanceAfter");
        assertMoney(sourceBefore.subtract(deposit), sourceAfter, "saldo de origen después de abrir ahorros");
        assertMoney(destinationBefore.add(deposit), destinationAfter, "saldo de la cuenta de ahorros después del depósito");
    }

    @Cuando("transfiere {word} desde su cuenta inicial a su cuenta de ahorros")
    public void transferFunds(String amount) {
        actor().attemptsTo(TransferFunds.of(new BigDecimal(amount)));
    }

    @Entonces("los saldos reflejan la transferencia de {word}")
    public void balancesReflectTransfer(String amount) {
        BigDecimal transfer = new BigDecimal(amount);
        assertMoney(((BigDecimal) actor().recall("transferSourceBefore")).subtract(transfer),
                actor().recall("transferSourceAfter"), "saldo de origen tras la transferencia");
        assertMoney(((BigDecimal) actor().recall("transferDestinationBefore")).add(transfer),
                actor().recall("transferDestinationAfter"), "saldo de destino tras la transferencia");
    }

    @Cuando("paga una factura por {word}")
    public void payBill(String amount) {
        actor().attemptsTo(PayBill.of(new BigDecimal(amount)));
    }

    @Entonces("el saldo de la cuenta pagadora disminuye por {word}")
    public void billPaymentUpdatesBalance(String amount) {
        BigDecimal payment = new BigDecimal(amount);
        assertMoney(((BigDecimal) actor().recall("billPaymentBefore")).subtract(payment),
                actor().recall("billPaymentAfter"), "saldo de cuenta tras pagar factura");
    }

    @Y("encuentra la transacción por el monto {word}")
    public void findTransaction(String amount) {
        BigDecimal searchAmount = new BigDecimal(amount);
        actor().attemptsTo(FindTransactionByAmount.of(searchAmount));
        String results = DisplayedText.of(ParaBankUi.TRANSACTION_RESULTS).answeredBy(actor());
        assertTrue("Los resultados deben incluir el monto buscado " + searchAmount,
                results.replace(",", "").contains(searchAmount.toPlainString()));
    }

    @Cuando("solicita un préstamo de {word} con pago inicial de {word}")
    public void requestLoan(String amount, String downPayment) {
        actor().attemptsTo(RequestLoan.forAmount(new BigDecimal(amount), new BigDecimal(downPayment)));
    }

    @Entonces("la solicitud de préstamo es rechazada")
    public void loanIsRejected() {
        String result = DisplayedText.of(ParaBankUi.LOAN_RESULT).answeredBy(actor()).toLowerCase();
        assertTrue("El resultado debe indicar rechazo: " + result,
                result.contains("denied") || result.contains("not approved") || result.contains("cannot grant"));
    }

    private Actor actor() {
        return OnStage.theActorInTheSpotlight();
    }

    private void assertMoney(BigDecimal expected, BigDecimal actual, String description) {
        assertEquals(description, 0, expected.compareTo(actual));
    }
}
