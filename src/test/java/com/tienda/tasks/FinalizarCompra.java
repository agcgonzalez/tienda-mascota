package com.tienda.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class FinalizarCompra implements Task {
    
    public static final Target FINISH_BUTTON = Target.the("botón finalizar")
            .locatedBy("#finish");
            
    public static FinalizarCompra ahora() {
        return Tasks.instrumented(FinalizarCompra.class);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(FINISH_BUTTON)
        );
    }
}
