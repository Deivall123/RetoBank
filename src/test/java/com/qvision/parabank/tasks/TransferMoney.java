package com.qvision.parabank.tasks;

import com.qvision.parabank.ui.ParaBankUi;
import java.math.BigDecimal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferMoney implements Task {
    private final String sourceAccount;
    private final String destinationAccount;
    private final BigDecimal amount;

    public TransferMoney(String sourceAccount, String destinationAccount, BigDecimal amount) {
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
    }

    public static TransferMoney fromTo(String sourceAccount, String destinationAccount, BigDecimal amount) {
        return Tasks.instrumented(TransferMoney.class, sourceAccount, destinationAccount, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ParaBankUi.TRANSFER_LINK),
                WaitUntil.the(ParaBankUi.TRANSFER_AMOUNT, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(amount.toPlainString()).into(ParaBankUi.TRANSFER_AMOUNT),
                SelectFromOptions.byVisibleText(sourceAccount).from(ParaBankUi.FROM_ACCOUNT),
                SelectFromOptions.byVisibleText(destinationAccount).from(ParaBankUi.TO_ACCOUNT),
                Click.on(ParaBankUi.TRANSFER_BUTTON),
                WaitUntil.the(ParaBankUi.TRANSFER_RESULT, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
