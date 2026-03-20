package co.com.screenplay.bonite.task;

import co.com.screenplay.bonite.models.Usuario;
import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.screenplay.bonite.ui.RegistrarUsuarioUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarUsuario implements Task {

    private Usuario usuario;

    public RegistrarUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public static RegistrarUsuario conDatos(Usuario usuario) {
        return Tasks.instrumented(RegistrarUsuario.class, usuario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTNREGISTRATE),

                WaitUntil.the(CAMPO_IDENTIFICACION, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(usuario.getIdentificacion()).into(CAMPO_IDENTIFICACION),

                Enter.theValue(usuario.getNombre()).into(CAMPO_NOMBRES),
                Enter.theValue(usuario.getApellido()).into(CAMPO_APELLIDOS),
                Enter.theValue(usuario.getEmail()).into(CAMPO_EMAIL),
                Enter.theValue(usuario.getPassword()).into(CAMPO_PASSWORD),
                Enter.theValue(usuario.getPassword()).into(CAMPO_CONFIRMPASSWORD),

                Click.on(CHECK_NEWSLETTER),
                Click.on(CHECK_DATOS_PERSONALES),

                Click.on(BTN_REGISTRAR)
        );
    }
}