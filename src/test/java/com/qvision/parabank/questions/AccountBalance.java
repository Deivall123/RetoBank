package com.qvision.parabank.questions;

import java.math.BigDecimal;
import java.util.Locale;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class AccountBalance implements Question<BigDecimal> {
    private final Target target;

    private AccountBalance(Target target) {
        this.target = target;
    }

    public static AccountBalance displayedIn(Target target) {
        return new AccountBalance(target);
    }

    @Override
    public BigDecimal answeredBy(Actor actor) {
        String displayedValue = target.resolveFor(actor).getText();
        String normalized = displayedValue.replaceAll("[^0-9,.-]", "").replace(",", "");
        if (normalized.isBlank()) {
            throw new IllegalStateException("No se pudo interpretar el saldo mostrado: " + displayedValue);
        }
        return new BigDecimal(normalized).setScale(2);
    }
}
