# Informe: Aplicación del Interface Segregation Principle (ISP)

## 1. Datos generales

- **Asignatura:** Calidad de Software
- **Tema:** Principio de Segregación de Interfaces
- **Proyecto:** Sistema de dispositivos electrónicos
- **Estudiante:** ______________________________
- **Fecha:** ______________________________

## 2. Objetivo

Analizar una violación del Interface Segregation Principle en un sistema de dispositivos electrónicos y refactorizar el código para que cada clase dependa únicamente de las operaciones que realmente necesita.

## 3. Definición y propósito del principio

El Interface Segregation Principle establece que una clase no debe ser forzada a implementar interfaces que no utiliza.

Su propósito es dividir interfaces grandes y generales en interfaces pequeñas y específicas. Esto permite que cada clase implemente únicamente los métodos relacionados con sus responsabilidades reales.

## 4. Problemas comunes que resuelve

- Clases obligadas a implementar métodos que no necesitan.
- Métodos vacíos o que lanzan `UnsupportedOperationException`.
- Cambios en una interfaz grande que afectan innecesariamente a muchas clases.
- Bajo nivel de cohesión.
- Acoplamiento innecesario.
- Contratos que no representan correctamente las capacidades de los objetos.

## 5. Análisis del código inicial

El sistema inicial definía la interfaz `Device` con los métodos `turnOn()`, `turnOff()` y `charge()`.

Este diseño funciona para `Phone`, porque el teléfono puede realizar las tres operaciones. Sin embargo, `DisposableCamera` no puede recargarse. A pesar de ello, debía implementar `charge()` y lanzar una excepción.

La violación ocurre porque `DisposableCamera` depende de un método que no utiliza y no puede cumplir correctamente.

## 6. Refactorización aplicada

La interfaz `Device` fue reemplazada por interfaces específicas:

- `Switchable`: representa la capacidad de encenderse y apagarse.
- `Chargeable`: representa la capacidad de recargarse.
- `RechargeableDevice`: combina las capacidades anteriores para dispositivos que cumplen ambas.

Implementaciones:

- `Phone` implementa `RechargeableDevice`.
- `Tablet` implementa `RechargeableDevice`.
- `DisposableCamera` implementa únicamente `Switchable`.

De esta forma, la cámara desechable ya no necesita declarar un método `charge()` inválido.

## 7. Decisión de diseño importante

En una primera versión refactorizada se utilizaban conversiones como:

```java
((Chargeable) phone).charge();
```

Aunque esa conversión funcionaba cuando el objeto era realmente un teléfono, no era la opción más clara ni segura. Si se realizaba accidentalmente sobre una cámara desechable, podía producirse una `ClassCastException`.

Para evitarlo, se incorporó `RechargeableDevice`, una interfaz de composición que permite trabajar con dispositivos recargables sin utilizar conversiones de tipo.

## 8. Pruebas realizadas

Se implementaron tres pruebas automatizadas:

1. Verificar que `Phone` sea encendible, apagable y recargable.
2. Verificar que `DisposableCamera` sea encendible y apagable, pero no recargable.
3. Verificar que `Tablet` sea encendible, apagable y recargable.

Las pruebas también validan que las operaciones permitidas no generen excepciones.

## 9. Resultado esperado

El teléfono y la tablet deben encenderse, cargarse y apagarse correctamente. La cámara desechable debe encenderse y apagarse sin intentar recargarse. No debe producirse ninguna excepción durante la ejecución.

## 10. Comparación de resultados

| Criterio | Antes | Después |
|---|---|---|
| Interfaz principal | General y con métodos no aplicables | Interfaces específicas por capacidad |
| Cámara desechable | Implementaba `charge()` y lanzaba excepción | Solo implementa `Switchable` |
| Seguridad | Error durante la ejecución | El contrato previene operaciones inválidas |
| Flexibilidad | Baja | Alta |
| Cohesión | Baja | Alta |
| Extensibilidad | Cambios con mayor impacto | Nuevos dispositivos implementan solo lo necesario |

## 11. Evidencias requeridas

### Evidencia 1: estructura del proyecto

Insertar una captura que muestre las interfaces, implementaciones, clase `Main` y pruebas.

```markdown
![Estructura del proyecto](docs/evidencias/01-estructura-proyecto.png)
```

### Evidencia 2: pruebas automatizadas

Ejecutar:

```powershell
mvn clean test
```

Insertar una captura que muestre las pruebas aprobadas y `BUILD SUCCESS`.

```markdown
![Pruebas Maven](docs/evidencias/02-pruebas-maven.png)
```

### Evidencia 3: ejecución del sistema

Ejecutar:

```powershell
java -cp target\classes com.dayana.calidad.isp.Main
```

Insertar una captura que muestre que los dispositivos funcionan sin excepciones.

```markdown
![Ejecución del sistema](docs/evidencias/03-ejecucion-dispositivos.png)
```

### Evidencia 4: repositorio GitHub

Insertar una captura del repositorio con el código, README y evidencias.

```markdown
![Repositorio GitHub](docs/evidencias/04-repositorio-github.png)
```

## 12. Reflexión final

El principio ISP permitió corregir un contrato que obligaba a la cámara desechable a implementar una operación imposible. La segregación de interfaces representa de manera más honesta las capacidades de cada dispositivo y evita excepciones causadas por métodos innecesarios.

La refactorización también facilita agregar nuevos dispositivos. Por ejemplo, una tablet recargable puede implementar `RechargeableDevice`, mientras que otro dispositivo no recargable puede implementar únicamente `Switchable`. Cada clase depende solo de los métodos que realmente necesita.

## 13. Conclusión

Aplicar el Interface Segregation Principle mejoró la cohesión, redujo el acoplamiento y eliminó una excepción que era consecuencia de un contrato incorrecto. El sistema refactorizado es más claro, seguro, extensible y fácil de mantener.
