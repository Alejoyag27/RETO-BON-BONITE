package co.com.screenplay.bonite.stepdefinitions;

import co.com.screenplay.bonite.task.AgregarProducto;
import co.com.screenplay.bonite.task.ComprarPorCategoria;
import co.com.screenplay.bonite.task.Login;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static co.com.screenplay.bonite.questions.ProductoEnCarrito.visible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class CompraStepDefinition {

    @Managed(driver = "chrome")
    WebDriver driver;

    private Actor usuario;

    @Dado("que el {string} navega a la tienda")
    public void usuarioEnTienda(String nombre) {

        usuario = Actor.named(nombre);

        usuario.can(BrowseTheWeb.with(driver));

        usuario.attemptsTo(
                Open.url("https://www.bon-bonite.com/mi-cuenta/"),
                Login.conCredenciales("1007773368", "Alejoyag27*")
        );
    }

    @Cuando("selecciona una categoria {string} y agrega un producto")
    public void seleccionaCategoriaYAgregaProducto(String categoria) {
        usuario.attemptsTo(
                ComprarPorCategoria.llamada(categoria),
                AgregarProducto.alCarrito()
        );
    }

    @Entonces("el producto se visualiza en el carrito")
    public void validaCarrito() {
        usuario.should(
                seeThat(visible())
        );
    }
}