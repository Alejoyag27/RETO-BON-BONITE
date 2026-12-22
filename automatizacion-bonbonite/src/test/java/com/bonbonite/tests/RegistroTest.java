package com.bonbonite.tests;

import com.bonbonite.pages.DatosCuentaPage;
import com.bonbonite.pages.MiCuentaPage;
import com.bonbonite.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistroTest extends BaseTest {
    @Test(description = "CP01 - Ingreso y modificación de datos")
    public void ingresoYActualizacion() {
        var cuenta = new MiCuentaPage(driver);
        cuenta.abrir(Config.get("url"));
        cuenta.iniciarSesion(Config.get("cedula"));

        var datos = new DatosCuentaPage(driver);
        datos.abrir(Config.get("url"));
        datos.cambiarNombre(Config.get("nombreNuevo"));
        datos.abrir(Config.get("url"));
        Assert.assertEquals(datos.nombreActual(), Config.get("nombreNuevo"), "El nombre no se actualizó");
    }
}
