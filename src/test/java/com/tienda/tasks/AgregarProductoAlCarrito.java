package com.tienda.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class AgregarProductoAlCarrito implements Task {
    
    private final String producto;
    
    public static final Target BOTON_AGREGAR = Target.the("botón agregar al carrito")
            .locatedBy("//button[@id='add-to-cart-{0}']");
            
    public AgregarProductoAlCarrito(String producto) {
        this.producto = producto;
    }
    
    public static AgregarProductoAlCarrito conNombre(String producto) {
        return Tasks.instrumented(AgregarProductoAlCarrito.class, producto);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(BOTON_AGREGAR.of(producto.toLowerCase().replace(" ", "-")))
        );
    }
}
