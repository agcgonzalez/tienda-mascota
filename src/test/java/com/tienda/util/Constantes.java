package com.tienda.util;

public class Constantes {
    
    // URLs
    public static final String URL_BASE = "https://www.saucedemo.com/";
    public static final String URL_API = "https://petstore.swagger.io/v2/";
    public static final String URL_INVENTARIO = URL_BASE + "inventory.html";
    public static final String URL_CHECKOUT = URL_BASE + "checkout-step-one.html";
    
    // Mensajes
    public static final String MENSAJE_COMPRA_EXITOSA = "THANK YOU FOR YOUR ORDER";
    public static final String MENSAJE_ERROR_LOGIN = "Epic sadface: Username and password do not match any user in this service";
    
    // Credenciales
    public static final String USUARIO_ESTANDAR = "standard_user";
    public static final String CLAVE_ESTANDAR = "secret_sauce";
    
    // Textos para validaciones
    public static final String TITULO_INVENTARIO = "Products";
    public static final String TITULO_CHECKOUT = "Checkout: Your Information";
    
    // Nombres de productos
    public static final String PRODUCTO_MOCHILA = "Sauce Labs Backpack";
    public static final String PRODUCTO_BIKE_LIGHT = "Sauce Labs Bike Light";
    
    // Tiempo de espera
    public static final int TIEMPO_ESPERA = 10;
    
    private Constantes() {
        // Constructor privado para evitar instanciación
    }
}
