package com.qvision.parabank.interactions;

import com.qvision.parabank.ui.ParaBankUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

public class FillLoanRequestForm implements Interaction {
    private final String amount;
    private final String downPayment;

    public FillLoanRequestForm(String amount, String downPayment) {
        this.amount = amount;
        this.downPayment = downPayment;
    }

    public static FillLoanRequestForm with(String amount, String downPayment) {
        return Tasks.instrumented(FillLoanRequestForm.class, amount, downPayment);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(amount).into(ParaBankUi.LOAN_AMOUNT),
                Enter.theValue(downPayment).into(ParaBankUi.LOAN_DOWN_PAYMENT)
        );
    }
}
