package com.choucair.app.tasks;

import com.choucair.app.userinterface.UIPayment;
import io.appium.java_client.AppiumDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class MoverSlider implements Task {

    private final int porcentaje;

    public MoverSlider(int porcentaje) {
        this.porcentaje = porcentaje;
    }

    // Uso: MoverSlider.alPorcentaje(30)
    public static MoverSlider alPorcentaje(int porcentaje) {
        return new MoverSlider(porcentaje);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        //Obtenemos el driver de Appium
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }
        AppiumDriver appiumDriver = (AppiumDriver) driver;

        //Encontramos el slider en pantalla
        WebElement slider = UIPayment.AMOUNT_SLIDER.resolveFor(actor);

        // Calculamos desde dónde hasta dónde mover el dedo
        int inicioX   = slider.getLocation().getX();
        int centroY   = slider.getLocation().getY() + slider.getSize().getHeight() / 2;
        int ancho     = slider.getSize().getWidth();
        int destinoX  = inicioX + (ancho * porcentaje / 100);

        // Simulamos el gesto de arrastrar
        PointerInput dedo = new PointerInput(PointerInput.Kind.TOUCH, "dedo");
        Sequence arrastre = new Sequence(dedo, 1);
        arrastre.addAction(dedo.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), inicioX, centroY));
        arrastre.addAction(dedo.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        arrastre.addAction(dedo.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), destinoX, centroY));
        arrastre.addAction(dedo.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        appiumDriver.perform(Collections.singletonList(arrastre));
    }
}