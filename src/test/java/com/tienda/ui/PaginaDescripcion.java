package com.tienda.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaDescripcion {
    
    public static final Target CANCEL = Target.the("Botón Cancel")
            .locatedBy("//button[@id='cancel']");
            
    public static final Target FINISH = Target.the("Botón Finish")
            .locatedBy("//button[@id='finish']");
}