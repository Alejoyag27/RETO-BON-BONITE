package co.com.screenplay.bonite.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/",
        glue = "co.com.screenplay.bonite",
        tags = "@LoginExitoso or @EditarPerfil"
)
public class LoginRunner {
}