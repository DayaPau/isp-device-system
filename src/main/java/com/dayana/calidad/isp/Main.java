package com.dayana.calidad.isp;

public class Main {

    public static void main(String[] args) {
        RechargeableDevice phone = new Phone();
        operateRechargeableDevice(phone);

        System.out.println("---");

        Switchable camera = new DisposableCamera();
        operateSwitchableDevice(camera);

        System.out.println("---");

        RechargeableDevice tablet = new Tablet();
        operateRechargeableDevice(tablet);
    }

    private static void operateSwitchableDevice(Switchable device) {
        device.turnOn();
        device.turnOff();
    }

    private static void operateRechargeableDevice(RechargeableDevice device) {
        device.turnOn();
        device.charge();
        device.turnOff();
    }
}
