package com.dayana.calidad.isp;

public class DisposableCamera implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("La cámara desechable se está encendiendo.");
    }

    @Override
    public void turnOff() {
        System.out.println("La cámara desechable se está apagando.");
    }
}
