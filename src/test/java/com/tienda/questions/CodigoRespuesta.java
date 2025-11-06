package com.tienda.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.rest.SerenityRest;

public class CodigoRespuesta implements Question<Integer> {
    
    @Override
    public Integer answeredBy(Actor actor) {
        // Devuelve el código de estado de la última respuesta HTTP registrada por Serenity REST
        return Integer.valueOf(SerenityRest.lastResponse().statusCode());
    }

    public static CodigoRespuesta obtenido() {
        return new CodigoRespuesta();
    }
}
