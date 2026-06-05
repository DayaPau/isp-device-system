package com.dayana.calidad.isp;

public class Phone implements RechargeableDevice {

    @Override
    public void turnOn() {
        System.out.println("El teléfono se está encendiendo.");
    }

    @Override
    public void turnOff() {
        System.out.println("El teléfono se está apagando.");
    }

    @Override
    public void charge() {
        System.out.println("El teléfono se está cargando.");
    }
}
