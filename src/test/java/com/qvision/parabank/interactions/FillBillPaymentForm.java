package com.qvision.parabank.interactions;

import com.qvision.parabank.ui.ParaBankUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

public class FillBillPaymentForm implements Interaction {
    private final String amount;

    public FillBillPaymentForm(String amount) {
        this.amount = amount;
    }

    public static FillBillPaymentForm forAmount(String amount) {
        return Tasks.instrumented(FillBillPaymentForm.class, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String accountNumber = "123456789";
        actor.attemptsTo(
                Enter.theValue("Proveedor QA").into(ParaBankUi.PAYEE_NAME),
                Enter.theValue("200 Test Avenue").into(ParaBankUi.PAYEE_STREET),
                Enter.theValue("Testville").into(ParaBankUi.PAYEE_CITY),
                Enter.theValue("CA").into(ParaBankUi.PAYEE_STATE),
                Enter.theValue("90210").into(ParaBankUi.PAYEE_ZIP),
                Enter.theValue("5550100200").into(ParaBankUi.PAYEE_PHONE),
                Enter.theValue(accountNumber).into(ParaBankUi.PAYEE_ACCOUNT),
                Enter.theValue(accountNumber).into(ParaBankUi.PAYEE_ACCOUNT_CONFIRM),
                Enter.theValue(amount).into(ParaBankUi.BILL_AMOUNT)
        );
    }
}
