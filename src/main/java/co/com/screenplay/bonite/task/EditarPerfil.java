package co.com.screenplay.bonite.task;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.screenplay.bonite.ui.LoginUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EditarPerfil implements Task {

    private String nombre;
    private String apellido;

    public EditarPerfil(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public static EditarPerfil conDatos(String nombre, String apellido) {
        return Tasks.instrumented(EditarPerfil.class, nombre, apellido);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(PERFIL),
                Click.on(BTN_DATOS),
                WaitUntil.the(BTN_ACTUALIZAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BTN_ACTUALIZAR),
                WaitUntil.the(INPUT_NOMBRE, isVisible()).forNoMoreThan(10).seconds(),

                Clear.field(INPUT_NOMBRE),
                Enter.theValue(nombre).into(INPUT_NOMBRE),

                Clear.field(INPUT_APELLIDO),
                Enter.theValue(apellido).into(INPUT_APELLIDO),

                Click.on(BTN_GUARDAR)
        );
    }
}