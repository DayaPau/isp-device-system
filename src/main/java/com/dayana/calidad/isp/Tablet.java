package com.dayana.calidad.isp;

public class Tablet implements RechargeableDevice {

    @Override
    public void turnOn() {
        System.out.println("La tablet se está encendiendo.");
    }

    @Override
    public void turnOff() {
        System.out.println("La tablet se está apagando.");
    }

    @Override
    public void charge() {
        System.out.println("La tablet se está cargando.");
    }
}
