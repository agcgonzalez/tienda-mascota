package com.tienda.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.cucumber.datatable.DataTable;
import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class RegistroStepDefinitions {
// Estado simple en memoria para simular el flujo
private String usuario;
	private String paginaActual;
	private String productoSeleccionado;
	private List<String> carrito = new ArrayList<>();
	private Map<String, String> datosEnvio = new HashMap<>();
	private String mensajeConfirmacion;

	@Given("que el usuario ha iniciado sesión en la tienda")
	public void usuario_ha_iniciado_sesion() {
		// Simular inicio de sesión
		this.usuario = "usuario_simulado";
		System.out.println("Usuario autenticado: " + usuario);
	}

	@And("se encuentra en la página de inventario")
	public void se_encuentra_en_pagina_inventario() {
		this.paginaActual = "inventario";
		System.out.println("Navegando a la página: " + paginaActual);
	}

	@When("selecciona el producto {string}")
	public void selecciona_el_producto(String producto) {
		this.productoSeleccionado = producto;
		System.out.println("Producto seleccionado: " + productoSeleccionado);
	}

	@And("agrega el producto al carrito de compras")
	public void agrega_producto_al_carrito() {
		if (this.productoSeleccionado != null) {
			carrito.add(this.productoSeleccionado);
			System.out.println("Producto agregado al carrito: " + this.productoSeleccionado);
		} else {
			throw new AssertionError("No hay producto seleccionado para agregar al carrito.");
		}
	}

	@And("procede al checkout")
	public void procede_al_checkout() {
		this.paginaActual = "checkout";
		System.out.println("Procediendo al checkout con carrito: " + carrito);
	}

	@And("ingresa los datos de envío:")
	public void ingresa_los_datos_de_envio(DataTable table) {
		// Convertir tabla a mapa simple (espera pares: clave | valor)
		Map<String, String> mapa = table.asMap(String.class, String.class);
		// Normalizar claves y almacenar
		for (Map.Entry<String, String> entry : mapa.entrySet()) {
			String clave = entry.getKey().trim();
			String valor = entry.getValue().trim().replaceAll("^\"|\"$", ""); // quitar comillas si existen
			datosEnvio.put(clave, valor);
		}
		System.out.println("Datos de envío ingresados: " + datosEnvio);
	}

	@Then("debería ver un mensaje de confirmación de compra exitosa")
	public void deberia_ver_mensaje_confirmacion() {
		// Simular confirmación de compra
		if (!carrito.isEmpty() && datosEnvio.containsKey("Nombre")) {
			this.mensajeConfirmacion = "Confirmación: compra realizada con éxito";
		} else {
			this.mensajeConfirmacion = "Error: no se pudo procesar la compra";
		}

		System.out.println("Mensaje mostrado al usuario: " + mensajeConfirmacion);
		// Aserción que valida que el mensaje indique éxito
		Assert.assertTrue("Se esperaba un mensaje de compra exitosa", mensajeConfirmacion.toLowerCase().contains("compra") && mensajeConfirmacion.toLowerCase().contains("éxito") || mensajeConfirmacion.toLowerCase().contains("exito"));
	}
}
