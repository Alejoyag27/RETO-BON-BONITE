package co.com.screenplay.bonite.task;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.screenplay.bonite.ui.LoginUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Login implements Task {

    private String identificacion;
    private String password;

    public Login(String identificacion, String password) {
        this.identificacion = identificacion;
        this.password = password;
    }

    public static Login conCredenciales(String identificacion, String password) {
        return Tasks.instrumented(Login.class, identificacion, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(CAMPO_IDENTIFICACION_LOGIN, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(identificacion).into(CAMPO_IDENTIFICACION_LOGIN),

                Enter.theValue(password).into(CAMPO_PASSWORD_LOGIN),

                Click.on(BOTON_LOGIN)
        );
    }
}