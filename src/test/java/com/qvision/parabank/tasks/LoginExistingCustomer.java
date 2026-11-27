package com.qvision.parabank.tasks;

import com.qvision.parabank.config.ParaBankUrl;
import com.qvision.parabank.context.SharedCustomerContext;
import com.qvision.parabank.data.CustomerData;
import com.qvision.parabank.questions.DisplayedText;
import com.qvision.parabank.ui.ParaBankUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Locale;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginExistingCustomer implements Task {
    public LoginExistingCustomer() {
    }

    public static LoginExistingCustomer withRegisteredCustomer() {
        return Tasks.instrumented(LoginExistingCustomer.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        CustomerData customer = SharedCustomerContext.customer();
        actor.remember("customer", customer);
        actor.remember("username", customer.username());
        actor.remember("password", customer.password());
        rememberIfPresent(actor, "initialAccountNumber", SharedCustomerContext.initialAccountNumber());
        rememberIfPresent(actor, "savingsAccount", SharedCustomerContext.savingsAccountNumber());

        actor.attemptsTo(
                Open.url(ParaBankUrl.page("logout.htm")),
                Open.url(ParaBankUrl.base()),
                WaitUntil.the(ParaBankUi.LOGIN_USERNAME, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(customer.username()).into(ParaBankUi.LOGIN_USERNAME)
        );
        ParaBankUi.LOGIN_PASSWORD.resolveFor(actor).type(customer.password());
        actor.attemptsTo(
                Click.on(ParaBankUi.LOGIN_BUTTON),
                WaitUntil.the(ParaBankUi.ACCOUNT_OVERVIEW, isVisible()).forNoMoreThan(20).seconds()
        );
        String welcome = DisplayedText.of(ParaBankUi.LOGGED_IN_WELCOME).answeredBy(actor);
        String expectedWelcome = "Welcome " + customer.firstName() + " " + customer.lastName();
        if (!welcome.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ")
                .equals(expectedWelcome.toLowerCase(Locale.ROOT))) {
            throw new IllegalStateException(
                    "ParaBank mostró una identidad distinta a la esperada después del login. "
                            + "Revise las credenciales y la sesión del navegador."
            );
        }

        var accounts = ParaBankUi.ACCOUNT_LINKS.resolveAllFor(actor);
        if (SharedCustomerContext.initialAccountNumber() == null && !accounts.isEmpty()) {
            SharedCustomerContext.storeInitialAccountNumber(accounts.get(0).getText().trim());
            actor.remember("initialAccountNumber", SharedCustomerContext.initialAccountNumber());
        }
    }

    private void rememberIfPresent(Actor actor, String key, String value) {
        if (value != null && !value.isBlank()) {
            actor.remember(key, value);
        }
    }
}
