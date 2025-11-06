package com.tienda.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;


public class MensajeConfirmacionCompra implements Question<Boolean> {
    
    private static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación")
            .locatedBy(".complete-header");
    
    private final String mensajeEsperado;
    
    public MensajeConfirmacionCompra(String mensajeEsperado) {
        this.mensajeEsperado = mensajeEsperado;
    }
    
    public static MensajeConfirmacionCompra es(String mensaje) {
        return new MensajeConfirmacionCompra(mensaje);
    }
    
    @Override
    public Boolean answeredBy(Actor actor) {
        // Obtener el mensaje actual mostrado en la interfaz
        String mensajeActual = Text.of(MENSAJE_CONFIRMACION)
                .answeredBy(actor);
        
        // Verificar si el mensaje actual contiene el mensaje esperado
        boolean coincideMensaje = mensajeActual.contains(mensajeEsperado);
        
        // Registrar información para depuración
        actor.remember("Mensaje esperado", mensajeEsperado);
        actor.remember("Mensaje actual", mensajeActual);
        actor.remember("¿Coinciden?", coincideMensaje ? "Sí" : "No");
        
        return coincideMensaje;
    }
}
