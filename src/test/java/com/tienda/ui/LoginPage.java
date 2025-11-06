package com.tienda.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
	// Target para el input[type=submit] con id "login-button" usando XPath
	public static final Target LOGIN_BUTTON = Target.the("login button")
		.locatedBy("//input[@id='login-button']");
    public static final Target USERNAME = Target.the("username")
        .locatedBy("//input[@id='user-name']");
    public static final Target PASSWORD = Target.the("password field")
        .locatedBy("//input[@id='password']");

	// Ejemplo alternativo por XPath (más específico):
	// public static final Target LOGIN_BUTTON_XPATH = Target.the("login button")
	//     .located(By.xpath("//input[@type='submit' and @id='login-button' and @data-test='login-button']"));
}