package com.qvision.parabank.tasks;

import com.qvision.parabank.questions.AccountBalance;
import com.qvision.parabank.ui.ParaBankUi;
import java.math.BigDecimal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferFunds implements Task {
    private final BigDecimal amount;

    public TransferFunds(BigDecimal amount) {
        this.amount = amount;
    }

    public static TransferFunds of(BigDecimal amount) {
        return Tasks.instrumented(TransferFunds.class, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(CreateSavingsAccount.withOpeningDeposit(new BigDecimal("100.00")));
        String sourceAccount = actor.recall("sourceAccount");
        String savingsAccount = actor.recall("savingsAccount");
        BigDecimal sourceBefore = (BigDecimal) actor.recall("sourceBalanceAfter");
        BigDecimal destinationBefore = (BigDecimal) actor.recall("destinationBalanceAfter");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("El monto de la transferencia debe ser mayor que cero.");
        }
        if (sourceBefore.compareTo(amount) < 0) {
            throw new IllegalStateException(
                    "Fondos insuficientes para la transferencia: saldo "
                            + sourceBefore.toPlainString() + ", monto " + amount.toPlainString()
            );
        }
        actor.remember("transferAmount", amount);
        actor.remember("transferSourceBefore", sourceBefore);
        actor.remember("transferDestinationBefore", destinationBefore);
        actor.attemptsTo(
                TransferMoney.fromTo(sourceAccount, savingsAccount, amount),
                Click.on(ParaBankUi.ACCOUNT_OVERVIEW_LINK),
                WaitUntil.the(ParaBankUi.ACCOUNT_OVERVIEW, isVisible()).forNoMoreThan(10).seconds()
        );
        actor.remember("transferSourceAfter", AccountBalance.displayedIn(ParaBankUi.FIRST_ACCOUNT_BALANCE).answeredBy(actor));
        actor.remember("transferDestinationAfter", AccountBalance.displayedIn(ParaBankUi.SECOND_ACCOUNT_BALANCE).answeredBy(actor));
    }
}
