package com.tienda.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.tienda" // ampliar glue al paquete raíz para asegurar que se detecten step definitions y hooks
    },
    plugin = {
        "pretty",
        "html:target/site/cucumber-reports.html",
        "json:target/cucumber.json"
    },
    monochrome = true,
    tags = "@navegacion or @registro or @checkout"
)
public class CucumberRunnerTest {
    // Clase vacía: el runner se configura mediante las anotaciones anteriores.
}
