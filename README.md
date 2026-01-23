# Proyecto de Radio - Hoja de Trabajo 1

## Descripción
Simulación de un radio de carro con capacidades AM/FM y 12 botones de preajustes.

## Autores
- Iván Roblero
- Daniel Hernandez
- Maria Marroquin

## Características
- Radio con bandas AM y FM
- Frecuencias AM: 530-1610 (múltiplos de 10)
- Frecuencias FM: 87.9-107.9 (múltiplos de 0.2)
- 12 botones de memoria para guardar emisoras favoritas
- Interfaz de menú interactiva

## Compilación y Ejecución

### Compilar el programa
```bash
javac IRadio.java CarRadio.java RadioProgram.java
```

### Ejecutar el programa
```bash
java RadioProgram
```

### Compilar y ejecutar pruebas JUnit
```bash
javac -cp .;junit-4.13.2.jar;hamcrest-core-1.3.jar CarRadioTest.java
java -cp .;junit-4.13.2.jar;hamcrest-core-1.3.jar org.junit.runner.JUnitCore CarRadioTest
```

## Estructura del Proyecto
- `IRadio.java` - Interfaz que define el contrato del radio
- `CarRadio.java` - Implementación del radio de carro
- `RadioProgram.java` - Programa principal con menú interactivo
- `CarRadioTest.java` - Pruebas unitarias con JUnit

## Uso del Programa
1. Prende el radio
2. Cambia de AM a FM
3. Avanza en el dial de emisoras
4. Guarda emisoras en botones (1-12)
5. Selecciona emisoras guardadas
6. Apaga el radio
