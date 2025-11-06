package com.tienda.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaInventario {
    
    public static final Target ADD_TO_CART_SAUCE_LABS_BACKPACK = Target.the("Botón Add to Cart para Sauce Labs Backpack")
            .locatedBy("//button[@id='add-to-cart-sauce-labs-backpack']");

    public static final Target SHOPPING_CART_CONTAINER = Target.the("Botón Add shopping cart para Sauce Labs Backpack")
            .locatedBy("//div[@id='shopping_cart_container']");
}