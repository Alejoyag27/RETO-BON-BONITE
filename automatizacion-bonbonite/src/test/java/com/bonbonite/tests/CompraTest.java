package com.bonbonite.tests;

import org.openqa.selenium.By;
import com.bonbonite.pages.*;
import com.bonbonite.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CompraTest extends BaseTest {

    @Test(description = "CP02 - Agregar producto al carrito")
    public void compraDeProducto() {

        var producto = new ProductoPage(driver);
        producto.abrirProducto(Config.get("urlProducto"));
        boolean tallaSeleccionada =
                producto.seleccionarTalla(Config.get("talla"));

        Assert.assertTrue(
                tallaSeleccionada,
                "No existe la talla configurada"
        );
        producto.agregarAlCarrito();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        System.out.println("URL después de agregar: "
                + driver.getCurrentUrl());
        System.out.println("===== CONTENIDO DE LA PÁGINA =====");
        System.out.println(
                driver.findElement(By.tagName("body")).getText()
        );
    }
}