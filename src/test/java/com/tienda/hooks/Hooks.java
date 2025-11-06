package com.tienda.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.actors.OnlineCast;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class Hooks {

	@Before(order = 0)
	public void prepararStage() {
		// Inicializa el Stage de Screenplay
		setTheStage(new OnlineCast());
	}

	@Before(order = 1)
	public void crearActor() {
		// Crea el actor sin forzar un WebDriver (evita depender de @Managed)
		theActorCalled("comprador");
	}

	@After
	public void limpiarDespuesEscenario(Scenario scenario) {
		// Solo limpiar el Stage; no se cierra WebDriver aquí porque no se gestiona
		try {
			drawTheCurtain();
		} catch (Exception e) {
			System.out.println("Advertencia al finalizar Stage: " + e.getMessage());
		}
	}
}
