package com.tienda.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCarro {
    
    public static final Target REMOVE_SAUCE_LABS_BIKE_LIGHT = Target.the("Botón Remove Sauce Labs Bike Light")
            .locatedBy("//button[@id='remove-sauce-labs-backpack']");
            
    public static final Target CONTINUE_SHOPPING = Target.the("Botón Continue Shopping")
            .locatedBy("//button[@id='continue-shopping']");
            
    public static final Target CHECKOUT = Target.the("Botón Checkout")
            .locatedBy("//button[@id='checkout']");
}