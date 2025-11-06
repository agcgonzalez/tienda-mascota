package com.tienda.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCheckout {
    
    public static final Target FIRST_NAME = Target.the("Campo First Name")
            .locatedBy("//input[@id='first-name']");
            
    public static final Target LAST_NAME = Target.the("Campo Last Name")
            .locatedBy("//input[@id='last-name']");
            
    public static final Target POSTAL_CODE = Target.the("Campo Postal Code")
            .locatedBy("//input[@id='postal-code']"); 
    public static final Target CANCEL = Target.the("Botón Cancel")
            .locatedBy("//button[@id='cancel']");
            
    public static final Target CONTINUE = Target.the("Botón Continue")
            .locatedBy("//input[@id='continue']");
}