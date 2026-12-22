package com.bonbonite.utils;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class Config {
    private static final Properties DATOS = new Properties();

    static {
        try (var archivo = Config.class.getResourceAsStream("/config.properties")) {
            DATOS.load(new InputStreamReader(archivo, StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Falta src/test/resources/config.properties", e);
        }
    }

    public static String get(String clave) {
        return DATOS.getProperty(clave).trim();
    }
}
