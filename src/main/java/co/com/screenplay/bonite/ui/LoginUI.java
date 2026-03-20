package co.com.screenplay.bonite.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginUI {

    public static final Target CAMPO_IDENTIFICACION_LOGIN = Target.the("campo identificacion login")
            .located(By.xpath("//input[@id='username']"));

    public static final Target CAMPO_PASSWORD_LOGIN = Target.the("campo password login")
            .located(By.xpath("//input[@id='password']"));

    public static final Target BOTON_LOGIN = Target.the("boton iniciar sesion")
            .located(By.xpath("//button[@type='submit'][contains(.,'Iniciar Sesión')]"));

    public static final Target TEXTO_BIENVENIDA = Target.the("texto bienvenida usuario")
            .located(By.xpath("//h3[contains(text(),'Hola')]"));

    public static final Target PERFIL = Target.the("boton perfil")
            .located(By.xpath("//a[contains(@id,'user-icon-wrap')]"));

    public static final Target BTN_DATOS = Target.the("boton datos")
            .located(By.xpath("(//a[contains(.,'Datos')])[1]"));

    public static final Target BTN_ACTUALIZAR = Target.the("boton actualizar informacion")
            .located(By.xpath("//button[contains(@class,'update-info-btn')]"));

    public static final Target INPUT_NOMBRE = Target.the("campo nombre")
            .located(By.xpath("//input[contains(@name,'first_name')]"));

    public static final Target INPUT_APELLIDO = Target.the("campo apellido")
            .located(By.xpath("//input[contains(@name,'last_name')]"));

    public static final Target BTN_GUARDAR = Target.the("boton guardar cambios")
            .located(By.xpath("(//button[@type='button'][contains(.,'Guardar')])[1]"));

    public static final Target MENSAJE_ACTUALIZACION = Target.the("mensaje actualizado")
            .located(By.xpath("//h3[contains(.,'Datos Personales')]"));
}