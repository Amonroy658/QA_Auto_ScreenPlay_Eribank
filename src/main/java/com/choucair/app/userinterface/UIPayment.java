package com.choucair.app.userinterface;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class UIPayment {

    public static final Target MAKE_PAYMENT_BTN = Target.the("Botón Make Payment").located(AppiumBy.xpath("//*[@text='Make Payment']"));
    public static final Target PHONE_TXT = Target.the("Campo Phone").located(AppiumBy.xpath("//*[@hint='Phone']"));
    public static final Target NAME_TXT = Target.the("Campo Name").located(AppiumBy.xpath("//*[@hint='Name']"));
    public static final Target AMOUNT_SLIDER = Target.the("Barra de monto").located(AppiumBy.xpath("//android.widget.SeekBar"));
    public static final Target SELECT_BTN = Target.the("Botón Select país").located(AppiumBy.xpath("//*[@text='Select']"));
    public static final Target PAIS_ITEM = Target.the("País seleccionado").locatedBy("//*[@text='{0}']");
    public static final Target SEND_PAYMENT_BTN = Target.the("Botón Send Payment").located(AppiumBy.xpath("//*[@text='Send Payment']"));
    public static final Target YES_BTN = Target.the("Botón Yes").located(AppiumBy.id("android:id/button1"));


}