package com.qvision.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class DisplayedText implements Question<String> {
    private final Target target;

    private DisplayedText(Target target) {
        this.target = target;
    }

    public static DisplayedText of(Target target) {
        return new DisplayedText(target);
    }

    @Override
    public String answeredBy(Actor actor) {
        return target.resolveFor(actor).getText().trim();
    }
}
