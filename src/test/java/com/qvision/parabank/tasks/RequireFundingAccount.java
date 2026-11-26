package com.qvision.parabank.tasks;

import com.qvision.parabank.ui.ParaBankUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class RequireFundingAccount implements Task {
    public RequireFundingAccount() {
    }

    public static RequireFundingAccount forCustomerOperations() {
        return Tasks.instrumented(RequireFundingAccount.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (ParaBankUi.ACCOUNT_LINKS.resolveAllFor(actor).isEmpty()) {
            throw new IllegalStateException(
                    "ParaBank registró el cliente, pero no le asignó una cuenta de origen. "
                            + "Las operaciones bancarias requieren que el entorno aprovisione una cuenta."
            );
        }
    }
}
