package co.com.screenplay.bonite.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.screenplay.bonite.ui.TiendaUI.CONTADOR_CARRITO;

public class ProductoEnCarrito implements Question<Boolean> {

    public static ProductoEnCarrito visible() {
        return new ProductoEnCarrito();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return CONTADOR_CARRITO.resolveFor(actor).isPresent();
    }
}