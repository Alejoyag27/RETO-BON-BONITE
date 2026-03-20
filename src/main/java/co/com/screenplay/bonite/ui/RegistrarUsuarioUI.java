package co.com.screenplay.bonite.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class RegistrarUsuarioUI {

    public static final Target BTNREGISTRATE = Target.the("boton ir a registro")
            .located(By.xpath("//span[contains(@id,'show_register')]"));
    public static final Target CAMPO_IDENTIFICACION = Target.the("campo identificacion").located(By.xpath("//input[contains(@id,'reg_username')]"));
    public static final Target CAMPO_NOMBRES = Target.the("campo nombres").located(By.xpath("//input[contains(@id,'first_name')]"));
    public static final Target CAMPO_APELLIDOS = Target.the("campo apellidos").located(By.xpath("//input[contains(@id,'last_name')]"));
    public static final Target CAMPO_EMAIL = Target.the("campo email").located(By.xpath("//input[contains(@id,'reg_email')]"));
    public static final Target CAMPO_PASSWORD = Target.the("campo contraseña").located(By.xpath("//input[@id='reg_password']"));
    public static final Target CAMPO_CONFIRMPASSWORD = Target.the("campo confirmar contraseña").located(By.xpath("//input[contains(@id,'reg_password2')]"));
    public static final Target CHECK_NEWSLETTER = Target.the("checkbox newsletter")
            .located(By.xpath("//input[contains(@id,'newsletter_authorization')]"));
    public static final Target CHECK_DATOS_PERSONALES = Target.the("checkbox autorizacion datos")
            .located(By.xpath("//input[contains(@id,'privacy_policy_reg')]"));
    public static final Target BTN_REGISTRAR = Target.the("boton registrarme")
            .located(By.xpath("//button[@type='submit'][contains(.,'Registrarme')]"));

}
