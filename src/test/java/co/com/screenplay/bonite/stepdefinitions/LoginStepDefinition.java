package co.com.screenplay.bonite.stepdefinitions;

import co.com.screenplay.bonite.models.Usuario;
import co.com.screenplay.bonite.task.Login;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;
import co.com.screenplay.bonite.task.EditarPerfil;
import java.util.List;

public class LoginStepDefinition {

    @Managed(driver = "chrome")
    WebDriver driver;

    private Actor alejandro;

    @Dado("que {string} inicia sesion en el sitio web bonite")
    public void iniciarSesionBonite(String usuario) {
        alejandro = Actor.named(usuario);
        alejandro.can(BrowseTheWeb.with(driver));
        driver.get("https://www.bon-bonite.com/mi-cuenta/");
    }

    @Cuando("el usuario inicia sesión con credenciales:")
    public void loginConDatos(List<Usuario> datos) {

        Usuario usuario = datos.get(0);

        alejandro.attemptsTo(
                Login.conCredenciales(
                        usuario.getIdentificacion(),
                        usuario.getPassword()
                )
        );
    }

    @Entonces("el usuario debería ver su cuenta correctamente")
    public void validarLogin() {
    }

    @Cuando("el usuario modifica sus datos personales")
    public void modificarDatos() {
        alejandro.attemptsTo(
                EditarPerfil.conDatos("Dorys", "Mora")
        );
    }

    @Entonces("los datos se actualizan correctamente")
    public void validarActualizacion() {
    }
}