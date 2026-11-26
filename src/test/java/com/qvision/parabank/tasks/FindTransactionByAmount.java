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

public class FindTransactionByAmount implements Task {
    private final BigDecimal amount;

    public FindTransactionByAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public static FindTransactionByAmount of(BigDecimal amount) {
        return Tasks.instrumented(FindTransactionByAmount.class, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String account = actor.recall("billPaymentAccount");
        actor.attemptsTo(
                Click.on(ParaBankUi.FIND_TRANSACTIONS_LINK),
                WaitUntil.the(ParaBankUi.FIND_AMOUNT, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(account).from(ParaBankUi.FROM_ACCOUNT),
                Enter.theValue(amount.toPlainString()).into(ParaBankUi.FIND_AMOUNT),
                Click.on(ParaBankUi.FIND_BUTTON),
                WaitUntil.the(ParaBankUi.TRANSACTION_RESULTS, isVisible()).forNoMoreThan(15).seconds()
        );
        actor.remember("transactionSearchAmount", amount);
    }
}
