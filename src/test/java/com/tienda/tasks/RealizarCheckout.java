package com.tienda.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

public class RealizarCheckout implements Task {
    
    private final String nombre;
    private final String apellido;
    private final String codigoPostal;
    
    public static final Target FIRST_NAME = Target.the("campo nombre")
            .locatedBy("#first-name");
    public static final Target LAST_NAME = Target.the("campo apellido")
            .locatedBy("#last-name");
    public static final Target POSTAL_CODE = Target.the("código postal")
            .locatedBy("#postal-code");
    public static final Target CONTINUE_BUTTON = Target.the("botón continuar")
            .locatedBy("#continue");
    
    public RealizarCheckout(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }
    
    public static RealizarCheckout conDatos(String nombre, String apellido, String codigoPostal) {
        return Tasks.instrumented(RealizarCheckout.class, nombre, apellido, codigoPostal);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(nombre).into(FIRST_NAME),
            Enter.theValue(apellido).into(LAST_NAME),
            Enter.theValue(codigoPostal).into(POSTAL_CODE),
            Click.on(CONTINUE_BUTTON)
        );
    }
}
