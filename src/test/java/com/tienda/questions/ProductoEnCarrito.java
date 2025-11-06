package com.tienda.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.questions.Text;

public class ProductoEnCarrito implements Question<Boolean> {
    
    private final String nombreProducto;
    
    private static final Target ITEM_CARRITO = Target.the("producto en carrito")
            .locatedBy("//div[@class='cart_item'][contains(.,'{0}')]");
    
    public ProductoEnCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }
    
    public static ProductoEnCarrito conNombre(String nombreProducto) {
        return new ProductoEnCarrito(nombreProducto);
    }
    
    @Override
    public Boolean answeredBy(Actor actor) {
        // Obtiene el texto visible del elemento del carrito
        String productoEnCarritoTexto = Text.of(ITEM_CARRITO.of(nombreProducto))
                .answeredBy(actor);
        
        // Verifica si el producto está en el carrito
        boolean productoPresente = productoEnCarritoTexto.contains(nombreProducto);
        
        // Log para depuración
        actor.remember("Producto buscado", nombreProducto);
        actor.remember("Producto encontrado", productoPresente ? "Sí" : "No");
        
        return productoPresente;
    }
}
