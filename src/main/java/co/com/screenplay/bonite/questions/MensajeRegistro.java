package co.com.screenplay.bonite.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import static co.com.screenplay.bonite.ui.LoginUI.TEXTO_BIENVENIDA;

public class MensajeRegistro implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return Text.of(TEXTO_BIENVENIDA).answeredBy(actor).contains("Hola");
    }

    public static MensajeRegistro exitoso() {
        return new MensajeRegistro();
    }
}