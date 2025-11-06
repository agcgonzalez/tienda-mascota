package com.tienda.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaConfirmacion {
    
    public static final Target BACK_TO_PRODUCTS = Target.the("Botón Back to Products")
            .locatedBy("//button[@id='back-to-products']");
}