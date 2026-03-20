package co.com.screenplay.bonite.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TiendaUI {

    public static final Target BTN_TIENDA = Target.the("menu tienda")
            .located(By.xpath("//a[contains(.,'Tienda') or contains(.,'Shop')]"));
    public static final Target CONTADOR_CARRITO = Target.the("contador carrito")
            .locatedBy("//div[contains(@class,'cart-contents-count') and not(text()='0')]");
    public static final Target ICONO_CARRITO = Target.the("icono carrito")
            .locatedBy("//a[contains(@class,'cart-contents')]");

}