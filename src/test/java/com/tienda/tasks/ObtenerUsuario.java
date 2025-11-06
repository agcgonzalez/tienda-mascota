package com.tienda.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ObtenerUsuario implements Task {

    private final String username;

    public ObtenerUsuario(String username) {
        this.username = username;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Get.resource("/user/" + username)
        );
    }

    public static ObtenerUsuario porUsername(String username) {
        return instrumented(ObtenerUsuario.class, username);
}
}