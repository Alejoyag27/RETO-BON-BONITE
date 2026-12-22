package com.bonbonite.tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.nio.file.*;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void abrirNavegador() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void cerrarNavegador(ITestResult resultado) throws Exception {
        if (driver == null) return;
        try {
            byte[] foto = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path carpeta = Files.createDirectories(Path.of("target", "evidencias"));
            String estado = resultado.isSuccess() ? "OK" : "FALLO";
            Files.write(carpeta.resolve(estado + "_" + resultado.getName() + "_" + System.currentTimeMillis() + ".png"), foto);
        } finally {
            driver.quit();
        }
    }
}
