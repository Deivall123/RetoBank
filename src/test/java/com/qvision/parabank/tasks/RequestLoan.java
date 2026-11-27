package com.qvision.parabank.tasks;

import com.qvision.parabank.interactions.FillLoanRequestForm;
import com.qvision.parabank.ui.ParaBankUi;
import java.math.BigDecimal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RequestLoan implements Task {
    private final BigDecimal amount;
    private final BigDecimal downPayment;

    public RequestLoan(BigDecimal amount, BigDecimal downPayment) {
        this.amount = amount;
        this.downPayment = downPayment;
    }

    public static RequestLoan forAmount(BigDecimal amount, BigDecimal downPayment) {
        return Tasks.instrumented(RequestLoan.class, amount, downPayment);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(RequireFundingAccount.forCustomerOperations());
        String account = actor.recall("initialAccountNumber");
        if (account == null) {
            account = com.qvision.parabank.questions.DisplayedText.of(ParaBankUi.FIRST_ACCOUNT_LINK).answeredBy(actor);
        }
        actor.remember("loanAmount", amount);
        actor.attemptsTo(
                Click.on(ParaBankUi.REQUEST_LOAN_LINK),
                WaitUntil.the(ParaBankUi.LOAN_AMOUNT, isVisible()).forNoMoreThan(10).seconds(),
                FillLoanRequestForm.with(amount.toPlainString(), downPayment.toPlainString()),
                SelectFromOptions.byVisibleText(account).from(ParaBankUi.FROM_ACCOUNT),
                Click.on(ParaBankUi.LOAN_BUTTON),
                WaitUntil.the(ParaBankUi.LOAN_RESULT, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
