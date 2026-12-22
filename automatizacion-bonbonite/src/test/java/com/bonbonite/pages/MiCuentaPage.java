package com.bonbonite.pages;

import org.openqa.selenium.*;

public class MiCuentaPage extends BasePage {
    private static final String REGISTRO = "//form[.//*[contains(.,'Registrarme') or @value='Registrarme']]";
    private static final String LOGIN = "//form[.//*[contains(.,'Iniciar Sesión') or @value='Iniciar Sesión']]";
    private final By salir = By.cssSelector("a[href*='customer-logout']");

    public MiCuentaPage(WebDriver driver) {
        super(driver);
    }

    private By campo(String formulario, String etiqueta) {
        return By.xpath(formulario + "//input[contains(@placeholder,'" + etiqueta + "')] | "
                + formulario + "//label[contains(.,'" + etiqueta + "')]/following::input[1]");
    }

    public void abrir(String urlBase) {
        driver.get(urlBase + "mi-cuenta/");
    }

    public void registrar(String cedula, String nombres, String apellidos, String correo, String clave) {
        clic(By.xpath("//*[contains(text(),'Regístrate')]"));
        escribir(campo(REGISTRO, "cédula"), cedula);
        escribir(campo(REGISTRO, "cédula"), cedula);
        escribir(campo(REGISTRO, "Nombres"), nombres);
        escribir(campo(REGISTRO, "Apellidos"), apellidos);
        escribir(campo(REGISTRO, "correo"), correo);
        escribir(campo(REGISTRO, "Contraseña"), clave);
        escribir(campo(REGISTRO, "Confirmar"), clave);
        var casillas = driver.findElements(By.xpath(REGISTRO + "//input[@type='checkbox']"));
        WebElement autorizacion = casillas.get(casillas.size() - 1);
        if (!autorizacion.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", autorizacion);
        }
        clic(By.xpath(REGISTRO + "//*[(self::button and contains(.,'Registrarme')) or @value='Registrarme']"));
    }

    public boolean sesionIniciada() {
        return existe(salir);
    }

    public void cerrarSesion() {
        clic(salir);
        visible(campo(LOGIN, "cédula"));
    }

    public void iniciarSesion(String cedula) {
        escribir(By.cssSelector("input[placeholder^='Ej.']"), cedula); // número de documento
        clic(By.xpath("//button[contains(translate(.,'CONTIUAR','contiuar'),'continuar')]"));
        System.out.println("Digita en Chrome el código del correo (2 minutos)");
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(120))
                .until(d -> !d.findElements(salir).isEmpty());
    }
}
