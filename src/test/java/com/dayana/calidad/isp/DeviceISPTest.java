package com.dayana.calidad.isp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeviceISPTest {

    @Test
    void phoneShouldBeSwitchableAndChargeable() {
        RechargeableDevice phone = new Phone();

        assertTrue(phone instanceof Switchable);
        assertTrue(phone instanceof Chargeable);
        assertDoesNotThrow(() -> {
            phone.turnOn();
            phone.charge();
            phone.turnOff();
        });
    }

    @Test
    void disposableCameraShouldBeSwitchableButNotChargeable() {
        Switchable camera = new DisposableCamera();

        assertTrue(camera instanceof Switchable);
        assertFalse(camera instanceof Chargeable);
        assertDoesNotThrow(() -> {
            camera.turnOn();
            camera.turnOff();
        });
    }

    @Test
    void tabletShouldBeSwitchableAndChargeable() {
        RechargeableDevice tablet = new Tablet();

        assertTrue(tablet instanceof Switchable);
        assertTrue(tablet instanceof Chargeable);
        assertDoesNotThrow(() -> {
            tablet.turnOn();
            tablet.charge();
            tablet.turnOff();
        });
    }
}
