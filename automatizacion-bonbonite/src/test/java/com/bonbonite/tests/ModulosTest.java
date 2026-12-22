package com.bonbonite.tests;

import com.bonbonite.pages.HomePage;
import com.bonbonite.utils.Config;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ModulosTest extends BaseTest {
    @DataProvider(name = "modulos")
    public Object[][] modulos() {
        return new Object[][]{
                {"Zapatos", "/categoria-producto/zapatos-mujer"},
                {"Bolsos", "/categoria-producto/bolsos-mujer"},
                {"Cinturones", "/categoria-producto/cinturones-mujer"},
                {"Accesorios", "/categoria-producto/accesorios-mujer"},
                {"Outlet", "/categoria-producto/outlet"},
                {"Bonos de regalo", "/categoria-producto/bonos-de-regalo"},
                {"Mi cuenta / Account", "/mi-cuenta"},
                {"PQRS", "/pqrs"}
        };
    }

    @Test(dataProvider = "modulos", description = "CP03 - Navegación de módulos")
    public void navegarModulo(String nombre, String ruta) {
        var inicio = new HomePage(driver);
        inicio.abrir(Config.get("url"));
        inicio.irAModulo(ruta);
        Assert.assertTrue(driver.getCurrentUrl().contains(ruta), "No abrió " + nombre);
        Assert.assertFalse(driver.getTitle().contains("Página no encontrada"), nombre + " da error 404");
    }
}
