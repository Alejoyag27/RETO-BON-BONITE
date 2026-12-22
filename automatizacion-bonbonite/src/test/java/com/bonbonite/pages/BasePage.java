package com.bonbonite.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    protected WebElement visible(By localizador) {
        return wait.until(d -> d.findElements(localizador).stream()
                .filter(WebElement::isDisplayed)
                .findFirst().orElse(null));
    }

    protected void clic(By localizador) {
        WebElement elemento = visible(localizador);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elemento);
        try {
            elemento.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
        }
    }

    protected void escribir(By localizador, String texto) {
        WebElement campo = visible(localizador);
        campo.clear();
        campo.sendKeys(texto);
    }

    public boolean existe(By localizador) {
        try {
            return visible(localizador) != null;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
