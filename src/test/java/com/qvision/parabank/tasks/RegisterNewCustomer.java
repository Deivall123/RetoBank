package com.qvision.parabank.tasks;

import com.qvision.parabank.config.ParaBankUrl;
import com.qvision.parabank.context.SharedCustomerContext;
import com.qvision.parabank.data.CustomerData;
import com.qvision.parabank.interactions.FillRegistrationForm;
import com.qvision.parabank.questions.DisplayedText;
import com.qvision.parabank.ui.ParaBankUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Locale;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegisterNewCustomer implements Task {
    private final CustomerData customer;

    public RegisterNewCustomer(CustomerData customer) {
        this.customer = customer;
    }

    public static RegisterNewCustomer withUniqueOrConfiguredData() {
        return Tasks.instrumented(RegisterNewCustomer.class, CustomerData.uniqueOrConfigured());
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember("customer", customer);
        actor.remember("username", customer.username());
        actor.remember("password", customer.password());
        actor.attemptsTo(
                Open.url(ParaBankUrl.page("register.htm")),
                WaitUntil.the(ParaBankUi.FIRST_NAME, isVisible()).forNoMoreThan(10).seconds(),
                FillRegistrationForm.with(customer),
                Click.on(ParaBankUi.REGISTER_BUTTON),
                WaitUntil.the(ParaBankUi.REGISTRATION_MESSAGE, isVisible()).forNoMoreThan(20).seconds()
        );
        String confirmation = DisplayedText.of(ParaBankUi.REGISTRATION_MESSAGE).answeredBy(actor);
        String normalizedConfirmation = confirmation.toLowerCase(Locale.ROOT);
        boolean alreadyRegistered = normalizedConfirmation.contains("username")
                && normalizedConfirmation.contains("already exists");
        if (!normalizedConfirmation.contains("created successfully") && !alreadyRegistered) {
            throw new IllegalStateException("El registro no confirmó la creación del cliente: " + confirmation);
        }
        if (alreadyRegistered) {
            SharedCustomerContext.storeCustomer(customer, null);
            actor.attemptsTo(LoginExistingCustomer.withRegisteredCustomer());
        } else {
            String welcome = DisplayedText.of(ParaBankUi.REGISTERED_WELCOME).answeredBy(actor);
            if (!welcome.toLowerCase(Locale.ROOT).contains(customer.username().toLowerCase(Locale.ROOT))) {
                throw new IllegalStateException("La sesión no corresponde al usuario recién registrado: " + welcome);
            }
            actor.attemptsTo(
                    Click.on(ParaBankUi.ACCOUNT_OVERVIEW_LINK),
                    WaitUntil.the(ParaBankUi.ACCOUNT_OVERVIEW, isVisible()).forNoMoreThan(20).seconds()
            );
        }
        var existingAccounts = ParaBankUi.ACCOUNT_LINKS.resolveAllFor(actor);
        String initialAccountNumber = null;
        if (!existingAccounts.isEmpty()) {
            initialAccountNumber = existingAccounts.get(0).getText().trim();
            actor.remember("initialAccountNumber", initialAccountNumber);
        }
        SharedCustomerContext.storeCustomer(customer, initialAccountNumber);
    }
}
