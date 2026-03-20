package co.com.screenplay.bonite.stepdefinitions;

import co.com.screenplay.bonite.models.Usuario;
import co.com.screenplay.bonite.task.RegistrarUsuario;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class RegistroStepDefinition {

    @Managed(driver = "chrome")
    WebDriver driver;

    private Actor alejandro;

    @Dado("que {string} ingresa al sitio de bonite")
    public void queIngresaAlSitioDeBonite(String usuario) {
        alejandro = Actor.named(usuario);
        alejandro.can(BrowseTheWeb.with(driver));
        driver.get("https://www.bon-bonite.com/mi-cuenta/");
    }

    @Cuando("el usuario se registra con los siguientes datos:")
    public void registrarUsuario(List<Usuario> datos) {

        Usuario usuario = datos.get(0);

        alejandro.attemptsTo(
                RegistrarUsuario.conDatos(usuario)
        );
    }

    @Entonces("debería ver el mensaje {string}")
    public void validarMensaje(String mensaje) {
        // Luego conectamos con Question (por ahora déjalo así)
    }
}