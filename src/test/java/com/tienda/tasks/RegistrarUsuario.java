package com.tienda.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarUsuario implements Task {

    // Targets usados por la Task (ajustar selectores según la aplicación)
    public static final Target BOTON_ACCESO_REGISTRO = Target.the("botón abrir registro")
            .locatedBy("#open-register");
    public static final Target USERNAME_FIELD = Target.the("campo username")
            .locatedBy("#user-name");
    public static final Target PASSWORD_FIELD = Target.the("campo password")
            .locatedBy("#password");
    public static final Target BOTON_ENVIAR_REGISTRO = Target.the("botón registrar usuario")
            .locatedBy("#register-button");

    private final String username;
    private final String password;

    public RegistrarUsuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static RegistrarUsuario crearUsuario(String username, String password) {
        return Tasks.instrumented(RegistrarUsuario.class, username, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BOTON_ACCESO_REGISTRO),
                Enter.theValue(username).into(USERNAME_FIELD),
                Enter.theValue(password).into(PASSWORD_FIELD),
                Click.on(BOTON_ENVIAR_REGISTRO),
                Switch.toAlert().andAccept()
        );
    }
}

/* Clase adicional para crear checkout */
class CrearCheckout implements Task {

    // Targets para el checkout (ajustar selectores según la aplicación)
    public static final Target BOTON_ACCESO_CHECKOUT = Target.the("botón abrir checkout")
            .locatedBy("#open-checkout");
    public static final Target FIRST_NAME_FIELD = Target.the("campo first name")
            .locatedBy("#first-name");
    public static final Target LAST_NAME_FIELD = Target.the("campo last name")
            .locatedBy("#last-name");
    public static final Target ZIP_FIELD = Target.the("campo zip/postal code")
            .locatedBy("#postal-code");
    public static final Target BOTON_ENVIAR_CHECKOUT = Target.the("botón confirmar checkout")
            .locatedBy("#checkout-button");

    private final String firstName;
    private final String lastName;
    private final String zip;

    public CrearCheckout(String firstName, String lastName, String zip) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.zip = zip;
    }

    public static CrearCheckout crearCheckout(String firstName, String lastName, String zip) {
        return Tasks.instrumented(CrearCheckout.class, firstName, lastName, zip);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BOTON_ACCESO_CHECKOUT),
                Enter.theValue(firstName).into(FIRST_NAME_FIELD),
                Enter.theValue(lastName).into(LAST_NAME_FIELD),
                Enter.theValue(zip).into(ZIP_FIELD),
                Click.on(BOTON_ENVIAR_CHECKOUT),
                Switch.toAlert().andAccept()
        );
    }
}
