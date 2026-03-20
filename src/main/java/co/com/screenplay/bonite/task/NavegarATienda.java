package co.com.screenplay.bonite.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static co.com.screenplay.bonite.ui.TiendaUI.BTN_TIENDA;

public class NavegarATienda implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_TIENDA)
        );
    }

    public static NavegarATienda ir() {
        return new NavegarATienda();
    }
}