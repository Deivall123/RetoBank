package com.qvision.parabank.interactions;

import com.qvision.parabank.data.CustomerData;
import com.qvision.parabank.ui.ParaBankUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

public class FillRegistrationForm implements Interaction {
    private final CustomerData customer;

    public FillRegistrationForm(CustomerData customer) {
        this.customer = customer;
    }

    public static FillRegistrationForm with(CustomerData customer) {
        return Tasks.instrumented(FillRegistrationForm.class, customer);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(customer.firstName()).into(ParaBankUi.FIRST_NAME),
                Enter.theValue(customer.lastName()).into(ParaBankUi.LAST_NAME),
                Enter.theValue(customer.street()).into(ParaBankUi.STREET),
                Enter.theValue(customer.city()).into(ParaBankUi.CITY),
                Enter.theValue(customer.state()).into(ParaBankUi.STATE),
                Enter.theValue(customer.zipCode()).into(ParaBankUi.ZIP_CODE),
                Enter.theValue(customer.phone()).into(ParaBankUi.PHONE),
                Enter.theValue(customer.ssn()).into(ParaBankUi.SSN),
                Enter.theValue(customer.username()).into(ParaBankUi.USERNAME)
        );
        ParaBankUi.PASSWORD.resolveFor(actor).type(customer.password());
        ParaBankUi.CONFIRM_PASSWORD.resolveFor(actor).type(customer.password());
    }
}
