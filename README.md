# Refactorización con Interface Segregation Principle (ISP)

## Descripción

Este proyecto demuestra la aplicación del **Principio de Segregación de Interfaces (ISP)** mediante la refactorización de un sistema de dispositivos electrónicos.

El código original utilizaba una interfaz general `Device` que obligaba a todos los dispositivos a implementar los métodos `turnOn()`, `turnOff()` y `charge()`. Esto generaba un problema para `DisposableCamera`, porque una cámara desechable no puede recargarse y debía lanzar una excepción al ejecutar `charge()`.

## Definición del ISP

> Una clase no debe ser forzada a implementar interfaces que no utiliza.

El propósito del ISP es dividir interfaces grandes y generales en contratos pequeños y específicos, de manera que cada clase dependa únicamente de las capacidades que realmente necesita.

## Problema del código original

```java
interface Device {
    void turnOn();
    void turnOff();
    void charge();
}
```

`DisposableCamera` estaba obligada a implementar `charge()`, aunque esa operación no tiene sentido para ella:

```java
@Override
public void charge() {
    throw new UnsupportedOperationException(
        "Disposable cameras cannot be charged."
    );
}
```

Esto causaba los siguientes problemas:

- Contrato incorrecto para dispositivos no recargables.
- Excepciones evitables durante la ejecución.
- Clases obligadas a implementar métodos innecesarios.
- Mayor acoplamiento y menor claridad del diseño.

## Solución refactorizada

La interfaz general fue dividida en capacidades específicas:

| Interfaz | Responsabilidad | Implementaciones |
|---|---|---|
| `Switchable` | Encender y apagar | `Phone`, `DisposableCamera`, `Tablet` |
| `Chargeable` | Recargar | `Phone`, `Tablet` |
| `RechargeableDevice` | Componer `Switchable` y `Chargeable` | `Phone`, `Tablet` |

`RechargeableDevice` no vuelve a crear una interfaz grande ni obliga a las cámaras a recargarse. Únicamente combina dos capacidades compatibles para evitar conversiones de tipo en el cliente.

## Estructura del proyecto

```text
isp-device-system/
├── docs/
│   └── evidencias/
├── src/
│   ├── main/java/com/dayana/calidad/isp/
│   │   ├── Chargeable.java
│   │   ├── DisposableCamera.java
│   │   ├── Main.java
│   │   ├── Phone.java
│   │   ├── RechargeableDevice.java
│   │   ├── Switchable.java
│   │   └── Tablet.java
│   └── test/java/com/dayana/calidad/isp/
│       └── DeviceISPTest.java
├── .gitignore
├── INFORME_ISP.md
├── pom.xml
└── README.md
```

## Ejecución

### Ejecutar las pruebas

```powershell
mvn clean test
```

Las pruebas verifican que:

- El teléfono puede encenderse, apagarse y cargarse.
- La cámara desechable puede encenderse y apagarse.
- La cámara desechable **no implementa** `Chargeable`.
- La tablet puede encenderse, apagarse y cargarse.
- Ningún escenario válido genera excepciones.

### Ejecutar el programa

```powershell
java -cp target\classes com.dayana.calidad.isp.Main
```

## Salida esperada

```text
El teléfono se está encendiendo.
El teléfono se está cargando.
El teléfono se está apagando.
---
La cámara desechable se está encendiendo.
La cámara desechable se está apagando.
---
La tablet se está encendiendo.
La tablet se está cargando.
La tablet se está apagando.
```

## Comparación antes y después

| Situación | Código original | Código refactorizado |
|---|---|---|
| Cámara desechable y `charge()` | Implementa el método y lanza excepción | No implementa `Chargeable` |
| Error al intentar cargar cámara | Aparece durante la ejecución | El diseño impide realizar la llamada |
| Agregar un dispositivo | Debe aceptar todos los métodos de `Device` | Implementa únicamente sus capacidades |
| Cohesión de interfaces | Baja | Alta |
| Flexibilidad | Menor | Mayor |

## Reflexión

La aplicación del ISP permitió convertir una interfaz general e incorrecta en contratos pequeños y específicos. Ahora cada dispositivo declara únicamente las capacidades que puede cumplir realmente.

`DisposableCamera` implementa solo `Switchable`, por lo que nunca se ve obligada a incluir un método `charge()` vacío o que lance una excepción. En cambio, `Phone` y `Tablet` implementan las capacidades necesarias para funcionar como dispositivos recargables.

La principal mejora es que el sistema evita errores desde el diseño. En el código original, el problema aparecía durante la ejecución mediante `UnsupportedOperationException`. En el código refactorizado, una cámara desechable no puede tratarse como un dispositivo recargable, porque no implementa ese contrato.

## Reflexión sobre la aplicación del ISP

El código original utilizaba una interfaz general llamada `Device`, la cual obligaba a todos los dispositivos a implementar los métodos `turnOn()`, `turnOff()` y `charge()`. Este diseño generaba un problema porque la clase `DisposableCamera` no puede recargarse, pero estaba obligada a implementar el método `charge()` y lanzar una excepción.

Para solucionar esta violación del Interface Segregation Principle, la interfaz original fue dividida en contratos más pequeños y específicos. La interfaz `Switchable` contiene únicamente las operaciones para encender y apagar, mientras que `Chargeable` representa la capacidad de recargarse.

La cámara desechable implementa solamente `Switchable`, debido a que únicamente puede encenderse y apagarse. Por otro lado, el teléfono y la tablet implementan las capacidades necesarias para funcionar como dispositivos recargables.

Esta refactorización permitió eliminar el método innecesario de la cámara desechable y evitar la excepción `UnsupportedOperationException`. Además, el código ahora representa correctamente las capacidades reales de cada dispositivo, posee mayor cohesión y facilita la incorporación de nuevos tipos de dispositivos.

El principio ISP demuestra que una interfaz debe actuar como un contrato específico. Una clase solamente debe implementar aquellos contratos que pueda cumplir completamente.


## Conclusión

El ISP enseña que las interfaces representan contratos de capacidades. Una clase solamente debe implementar los contratos que puede cumplir completamente. Al segregar interfaces, el código se vuelve más claro, cohesivo, flexible y seguro.

Aunque ISP y LSP pueden evitar métodos que lanzan `UnsupportedOperationException`, sus enfoques son diferentes: ISP evita contratos demasiado grandes, mientras LSP asegura que una implementación pueda sustituir correctamente al tipo que representa.

## Evidencias

Las capturas deben almacenarse en `docs/evidencias/`:

- `01-estructura-proyecto.png`
- `02-pruebas-maven.png`
- `03-ejecucion-dispositivos.png`
- `04-repositorio-github.png`

Cuando estén agregadas, pueden mostrarse en este README así:

```markdown
![Estructura del proyecto](docs/evidencias/01-estructura-proyecto.png)
![Pruebas Maven](docs/evidencias/02-pruebas-maven.png)
![Ejecución de dispositivos](docs/evidencias/03-ejecucion-dispositivos.png)
![Repositorio GitHub](docs/evidencias/04-repositorio-github.png)
```
