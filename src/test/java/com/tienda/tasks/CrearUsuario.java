package com.tienda.tasks;

import com.tienda.models.Usuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.serenitybdd.rest.SerenityRest;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CrearUsuario implements Task {

    private final Usuario usuario;

    public CrearUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Post.to("/user")
                .with(request -> request
                    .header("Content-Type", "application/json")
                    .body(usuario)
                )
        );
    }

    public static CrearUsuario conDatos(Usuario usuario) {
        return instrumented(CrearUsuario.class, usuario);
}
}