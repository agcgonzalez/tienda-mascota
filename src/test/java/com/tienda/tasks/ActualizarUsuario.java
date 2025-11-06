package com.tienda.tasks;

import com.tienda.models.Usuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ActualizarUsuario implements Task {

    private final Usuario usuario;

    public ActualizarUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Put.to("/user/" + usuario.getUsername())
                .with(request -> request
                    .header("Content-Type", "application/json")
                    .body(usuario)
                )
        );
    }

    public static ActualizarUsuario conDatos(Usuario usuario) {
        return instrumented(ActualizarUsuario.class, usuario);
}
}