package com.choucair.app.tasks;

import com.choucair.app.userinterface.UIPayment;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class RealizaPago implements Task {

    private String telefono;
    private String nombre;
    private String pais;
    // Agrega el campo
    private int porcentaje;

    // Actualiza el constructor
    public RealizaPago(String telefono, String nombre, int porcentaje, String pais) {
        this.telefono   = telefono;
        this.nombre     = nombre;
        this.porcentaje = porcentaje;
        this.pais       = pais;
    }

    // Actualiza el método estático
    public static RealizaPago conDatos(String telefono, String nombre, int porcentaje, String pais) {
        return new RealizaPago(telefono, nombre, porcentaje, pais);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(UIPayment.MAKE_PAYMENT_BTN),       // 1. Clic en Make Payment
                Enter.theValue(telefono).into(UIPayment.PHONE_TXT),  // 2. Escribe teléfono
                Enter.theValue(nombre).into(UIPayment.NAME_TXT),     // 3. Escribe nombre
                MoverSlider.alPorcentaje(porcentaje),              // ← línea nueva
                Click.on(UIPayment.SELECT_BTN),             // 4. Abre lista de países
                Click.on(UIPayment.PAIS_ITEM.of(pais)),     // 5. Selecciona el país
                Click.on(UIPayment.SEND_PAYMENT_BTN),       // 6. Envía el pago
                Click.on(UIPayment.YES_BTN)                 // 7. Confirma con Yes
        );
    }
}