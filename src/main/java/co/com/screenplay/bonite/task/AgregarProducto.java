package co.com.screenplay.bonite.task;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;

import static co.com.screenplay.bonite.ui.CategoriasUI.BTN_AGREGAR_CARRITO;

public class AgregarProducto implements Task {

    public static AgregarProducto alCarrito() {
        return Tasks.instrumented(AgregarProducto.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        try {
            js.executeScript("document.querySelector('#cookiescript_injected')?.remove();");
        } catch (Exception e) {}
        try { Thread.sleep(2000); } catch (Exception e) {}

        js.executeScript("arguments[0].scrollIntoView(true);", BTN_AGREGAR_CARRITO.resolveFor(actor));
        js.executeScript("arguments[0].click();", BTN_AGREGAR_CARRITO.resolveFor(actor));
    }
}