package com.bonbonite.pages;

import org.openqa.selenium.*;

public class CarritoPage extends BasePage {
    public CarritoPage(WebDriver driver) {
        super(driver);
    }

    public void abrir(String urlBase) {
        driver.get(urlBase + "carrito/");
    }

    public boolean tieneProductos() {
        return existe(By.cssSelector(".cart_item"));
    }

    public void irAPagar() {
        clic(By.cssSelector("a.checkout-button"));
    }

    public boolean formularioDePagoVisible() {
        return existe(By.cssSelector("form.checkout"));
    }
}
