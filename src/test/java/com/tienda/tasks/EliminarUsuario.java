package com.tienda.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Delete;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class EliminarUsuario implements Task {

    private final String username;

    public EliminarUsuario(String username) {
        this.username = username;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Delete.from("/user/" + username)
        );
    }

    public static EliminarUsuario porUsername(String username) {
        return instrumented(EliminarUsuario.class, username);
}
}