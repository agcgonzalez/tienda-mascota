package com.tienda.hooks;

import com.tienda.util.Constantes;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actions.Open;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class NavegacionHooks {

	@Before(value = "@navegacion", order = 2)
	public void navegarAURL() {
		// Intentar abrir la URL sólo si el actor tiene la habilidad apropiada.
		// Si no está disponible (p. ej. no se configuró WebDriver), se omite sin lanzar excepción.
		try {
			theActorInTheSpotlight().wasAbleTo(
				Open.url(Constantes.URL_BASE)
			);
		} catch (Exception e) {
			System.out.println("Navegación omitida (no hay WebDriver disponible): " + e.getMessage());
		}
	}
}
