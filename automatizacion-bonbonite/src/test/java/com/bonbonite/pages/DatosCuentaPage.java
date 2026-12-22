package com.bonbonite.pages;

import org.openqa.selenium.*;

public class DatosCuentaPage extends BasePage {
    private final By nombre = By.id("account_first_name");
    private final By guardar = By.name("save_account_details");

    public DatosCuentaPage(WebDriver driver) {
        super(driver);
    }

    public void abrir(String urlBase) {
        driver.get(urlBase + "mi-cuenta/edit-account/");
    }

    public void cambiarNombre(String nuevo) {
        escribir(nombre, nuevo);
        clic(guardar);
        visible(By.cssSelector(".woocommerce-message"));
    }

    public String nombreActual() {
        return visible(nombre).getAttribute("value");
    }
}
