package co.com.screenplay.bonite.utils;

import co.com.screenplay.bonite.models.Usuario;
import io.cucumber.java.DataTableType;

import java.util.Map;

public class DataTableTransformer {

    @DataTableType
    public Usuario transformarUsuario(Map<String, String> data) {

        Usuario usuario = new Usuario();

        usuario.setIdentificacion(data.get("identificacion"));
        usuario.setNombre(data.get("nombre"));
        usuario.setApellido(data.get("apellido"));
        usuario.setEmail(data.get("email"));
        usuario.setPassword(data.get("password"));

        return usuario;
    }
}