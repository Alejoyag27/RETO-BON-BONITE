package com.bonbonite.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void abrir(String urlBase)
    {
        driver.get(urlBase);
        By cookies = By.id("cookiescript_accept");
        if (existe(cookies)) clic(cookies);
    }

    public void irAModulo(String ruta) {
        clic(By.cssSelector("a[href*='" + ruta + "']"));
        wait.until(ExpectedConditions.urlContains(ruta));
    }
}
