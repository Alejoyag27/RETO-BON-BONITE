
package com.bonbonite.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
public class ProductoPage extends BasePage {
    private final By primerProducto = By.cssSelector("a[href*='/producto/']:not([href*='bono-de-regalo'])");
    private final By agregar =
            By.cssSelector("button.single_add_to_cart_button");

    public ProductoPage(WebDriver driver) {
        super(driver);
    }

    public void abrirProducto(String url) {
        driver.get(url);

        By cookies = By.id("cookiescript_accept");

        if (existe(cookies)) {
            clic(cookies);
            System.out.println("Cookies aceptadas");
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(primerProducto));

        List<WebElement> productos = driver.findElements(primerProducto);

        if (productos.isEmpty()) {
            throw new NoSuchElementException("No se encontraron productos");
        }
        String urlProducto = productos.get(0).getAttribute("href");
        System.out.println("Producto seleccionado: " + urlProducto);
        driver.get(urlProducto);

        System.out.println("URL del producto: " + driver.getCurrentUrl());
        visible(agregar);
    }

    public boolean seleccionarTalla(String talla) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        Object resultado = js.executeScript(
                "const select = document.querySelector('select[name=\"attribute_pa_talla\"]');" +

                        "if (!select) return 'NO_EXISTE';" +

                        "const opcion = Array.from(select.options).find(" +
                        "o => o.value === arguments[0]" +
                        ");" +

                        "if (!opcion) return 'NO_EXISTE_TALLA';" +

                        "select.value = opcion.value;" +

                        "select.dispatchEvent(new Event('input', {bubbles: true}));" +

                        "select.dispatchEvent(new Event('change', {bubbles: true}));" +

                        "return select.value;",
                talla
        );

        System.out.println("Resultado selección de talla: " + resultado);

        return talla.equals(String.valueOf(resultado));
    }

    public void agregarAlCarrito() {

        By botonAgregar = By.cssSelector("button.single_add_to_cart_button");

        WebElement boton = wait.until(
                ExpectedConditions.presenceOfElementLocated(botonAgregar)
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", boton
        );
        wait.until(ExpectedConditions.visibilityOf(boton));

        try {
            wait.until(ExpectedConditions.elementToBeClickable(botonAgregar)).click();

        } catch (ElementClickInterceptedException e) {

            System.out.println("El clic normal fue bloqueado. Intentando nuevamente...");

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", boton
            );
        }

        System.out.println("Se ejecutó el clic en AÑADIR AL CARRITO");
    }


}
