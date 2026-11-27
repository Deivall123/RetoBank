package com.qvision.parabank.tasks;

import com.qvision.parabank.context.SharedCustomerContext;
import com.qvision.parabank.questions.AccountBalance;
import com.qvision.parabank.questions.DisplayedText;
import com.qvision.parabank.ui.ParaBankUi;
import java.math.BigDecimal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CreateSavingsAccount implements Task {
    private final BigDecimal openingDeposit;

    public CreateSavingsAccount(BigDecimal openingDeposit) {
        this.openingDeposit = openingDeposit;
    }

    public static CreateSavingsAccount withOpeningDeposit(BigDecimal amount) {
        return Tasks.instrumented(CreateSavingsAccount.class, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(RequireFundingAccount.forCustomerOperations());
        if (openingDeposit.signum() <= 0) {
            throw new IllegalArgumentException("El depósito inicial debe ser mayor que cero.");
        }
        String sourceAccount = actor.recall("initialAccountNumber");
        if (sourceAccount == null) {
            sourceAccount = DisplayedText.of(ParaBankUi.FIRST_ACCOUNT_LINK).answeredBy(actor);
        }
        BigDecimal sourceBalanceBefore = AccountBalance.displayedIn(ParaBankUi.accountBalance(sourceAccount)).answeredBy(actor);
        if (sourceBalanceBefore.compareTo(openingDeposit) < 0) {
            throw new IllegalStateException(
                    "Fondos insuficientes en la cuenta " + sourceAccount
                            + ": saldo " + sourceBalanceBefore.toPlainString()
                            + ", depósito solicitado " + openingDeposit.toPlainString()
            );
        }
        actor.remember("sourceAccount", sourceAccount);
        actor.remember("sourceBalanceBefore", sourceBalanceBefore);
        actor.remember("openingDeposit", openingDeposit);
        actor.attemptsTo(
                Click.on(ParaBankUi.OPEN_ACCOUNT_LINK),
                WaitUntil.the(ParaBankUi.ACCOUNT_TYPE, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText("SAVINGS").from(ParaBankUi.ACCOUNT_TYPE),
                SelectFromOptions.byVisibleText(sourceAccount).from(ParaBankUi.FROM_ACCOUNT),
                Click.on(ParaBankUi.OPEN_ACCOUNT_BUTTON),
                WaitUntil.the(ParaBankUi.NEW_ACCOUNT_LINK, isVisible()).forNoMoreThan(15).seconds()
        );
        String savingsAccount = DisplayedText.of(ParaBankUi.NEW_ACCOUNT_LINK).answeredBy(actor);
        actor.remember("savingsAccount", savingsAccount);
        SharedCustomerContext.storeSavingsAccountNumber(savingsAccount);
        actor.attemptsTo(
                Click.on(ParaBankUi.NEW_ACCOUNT_LINK),
                WaitUntil.the(ParaBankUi.ACCOUNT_DETAILS_BALANCE, isVisible()).forNoMoreThan(10).seconds()
        );
        actor.remember("destinationBalanceBefore", AccountBalance.displayedIn(ParaBankUi.ACCOUNT_DETAILS_BALANCE).answeredBy(actor));
        actor.attemptsTo(
                TransferMoney.fromTo(sourceAccount, savingsAccount, openingDeposit),
                Click.on(ParaBankUi.ACCOUNT_OVERVIEW_LINK),
                WaitUntil.the(ParaBankUi.ACCOUNT_OVERVIEW, isVisible()).forNoMoreThan(10).seconds()
        );
        actor.remember("sourceBalanceAfter", AccountBalance.displayedIn(ParaBankUi.accountBalance(sourceAccount)).answeredBy(actor));
        actor.remember("destinationBalanceAfter", AccountBalance.displayedIn(ParaBankUi.accountBalance(savingsAccount)).answeredBy(actor));
    }
}
