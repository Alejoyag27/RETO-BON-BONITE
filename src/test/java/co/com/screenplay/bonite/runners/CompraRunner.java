package co.com.screenplay.bonite.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/compra.feature",
        glue = "co.com.screenplay.bonite",
        tags = "@CateoriasProductos or @ComprasProductos"
)
public class CompraRunner {
}