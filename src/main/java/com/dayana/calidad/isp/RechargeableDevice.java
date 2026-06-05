package com.dayana.calidad.isp;

/**
 * Interfaz de composición: representa un dispositivo que puede
 * encenderse, apagarse y recargarse sin volver a crear una interfaz grande.
 */
public interface RechargeableDevice extends Switchable, Chargeable {
    // No agrega métodos nuevos; únicamente combina capacidades compatibles.
}
