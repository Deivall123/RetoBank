package com.qvision.parabank.tasks;

import com.qvision.parabank.interactions.FillBillPaymentForm;
import com.qvision.parabank.questions.AccountBalance;
import com.qvision.parabank.ui.ParaBankUi;
import java.math.BigDecimal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PayBill implements Task {
    private final BigDecimal amount;

    public PayBill(BigDecimal amount) {
        this.amount = amount;
    }

    public static PayBill of(BigDecimal amount) {
        return Tasks.instrumented(PayBill.class, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(RequireFundingAccount.forCustomerOperations());
        String account = actor.recall("sourceAccount") == null
                ? null
                : actor.recall("sourceAccount");
        if (account == null) {
            account = com.qvision.parabank.questions.DisplayedText.of(ParaBankUi.FIRST_ACCOUNT_LINK).answeredBy(actor);
            actor.remember("sourceAccount", account);
        }
        BigDecimal balanceBefore = AccountBalance.displayedIn(ParaBankUi.FIRST_ACCOUNT_BALANCE).answeredBy(actor);
        actor.remember("billPaymentAccount", account);
        actor.remember("billPaymentBefore", balanceBefore);
        actor.remember("billPaymentAmount", amount);
        actor.attemptsTo(
                Click.on(ParaBankUi.BILL_PAY_LINK),
                WaitUntil.the(ParaBankUi.PAYEE_NAME, isVisible()).forNoMoreThan(10).seconds(),
                FillBillPaymentForm.forAmount(amount.toPlainString()),
                SelectFromOptions.byVisibleText(account).from(ParaBankUi.FROM_ACCOUNT),
                Click.on(ParaBankUi.BILL_PAY_BUTTON),
                WaitUntil.the(ParaBankUi.BILL_PAY_RESULT, isVisible()).forNoMoreThan(15).seconds()
        );
        actor.attemptsTo(
                Click.on(ParaBankUi.ACCOUNT_OVERVIEW_LINK),
                WaitUntil.the(ParaBankUi.ACCOUNT_OVERVIEW, isVisible()).forNoMoreThan(10).seconds()
        );
        actor.remember("billPaymentAfter", AccountBalance.displayedIn(ParaBankUi.FIRST_ACCOUNT_BALANCE).answeredBy(actor));
    }
}
