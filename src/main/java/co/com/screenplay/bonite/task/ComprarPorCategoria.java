package co.com.screenplay.bonite.task;

import net.serenitybdd.core.pages.ListOfWebElementFacades;
import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static co.com.screenplay.bonite.ui.CategoriasUI.*;
import static co.com.screenplay.bonite.ui.TiendaUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ComprarPorCategoria implements Task {

    private String categoria;

    public ComprarPorCategoria(String categoria) {
        this.categoria = categoria;
    }

    public static ComprarPorCategoria llamada(String categoria) {
        return Tasks.instrumented(ComprarPorCategoria.class, categoria);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        eliminarCookies(actor);
        actor.attemptsTo(
                WaitUntil.the(CATEGORIA(categoria), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CATEGORIA(categoria))
        );

        eliminarCookies(actor);
        actor.attemptsTo(
                WaitUntil.the(PRIMER_PRODUCTO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(PRIMER_PRODUCTO)
        );

        eliminarCookies(actor);
        ListOfWebElementFacades tallas = TALLAS.resolveAllFor(actor);
        boolean tallaSeleccionada = false;

        for (WebElement talla : tallas) {
            try {
                if (talla.isDisplayed() && talla.isEnabled()) {
                    talla.click();
                    Thread.sleep(1000);
                    if (BTN_CERRAR_MODAL.resolveFor(actor).isPresent()) {
                        System.out.println("Talla sin stock, cerrando modal");

                        BTN_CERRAR_MODAL.resolveFor(actor).click();
                        Thread.sleep(500);

                        continue; // 🔥 intenta siguiente talla
                    }

                    tallaSeleccionada = true;
                    break;
                }
            } catch (Exception e) {
            }
        }

        if (!tallaSeleccionada) {
            System.out.println("No se encontró talla disponible");
        }

        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();

        js.executeScript("arguments[0].scrollIntoView(true);", BTN_AGREGAR_CARRITO.resolveFor(actor));
        js.executeScript("arguments[0].click();", BTN_AGREGAR_CARRITO.resolveFor(actor));

        System.out.println("Producto agregado al carrito");
    }

    private void eliminarCookies(Actor actor) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();

            js.executeScript("document.querySelectorAll('[role=\"dialog\"]').forEach(e => e.remove());");
            js.executeScript("document.body.classList.remove('ReactModal__Body--open');");

        } catch (Exception e) {
        }
    }
}