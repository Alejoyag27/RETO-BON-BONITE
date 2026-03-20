package co.com.screenplay.bonite.ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CategoriasUI {

    public static Target CATEGORIA(String nombre) {
        return Target.the("categoria " + nombre)
                .locatedBy("//a[contains(.,'" + nombre + "')]");
    }

    public static final Target PRIMER_PRODUCTO = Target.the("primer producto")
            .located(By.cssSelector(".product-wrapper-with-variation a"));

    public static final Target TALLAS = Target.the("tallas")
            .locatedBy("//button[contains(@type,'button') and string-length(text()) <= 3]");

    public static final Target BTN_AGREGAR_CARRITO = Target.the("boton agregar carrito")
            .located(By.xpath("//button[contains(@class,'single_add_to_cart_button') and not(@disabled)]"));

    public static final Target BTN_CERRAR_MODAL = Target.the("cerrar modal sin stock")
            .locatedBy("//button[contains(@class,'close') or contains(.,'×') or contains(.,'X')]");
}