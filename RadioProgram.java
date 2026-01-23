import java.util.Scanner;

/**
 * Programa principal para la simulación del Radio.
 * Proporciona una interfaz basada en menú para controlar el radio.
 *
 * @author Daniel Hernandez, Ivan Roblero, Maria Marroquin
 * @version 1.0
 */
public class RadioProgram {

    /**
     * Método principal para ejecutar el programa del radio.
     *
     * @param args argumentos de línea de comando
     */
    public static void main(String[] args) {
        IRadio radio = new CarRadio();

        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        System.out.println("=================================");
        System.out.println("   SIMULADOR DE RADIO");
        System.out.println("=================================\n");

        while (!salir) {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1:
                        radio.encender();
                        System.out.println("\n>> El radio esta encendido");
                        mostrarEstadoActual(radio);
                        break;

                    case 2:
                        if (radio.estaEncendido()) {
                            radio.cambiarBanda();
                            System.out.println("\n>> Cambiado a banda " + radio.obtenerBanda());
                            mostrarEstadoActual(radio);
                        } else {
                            System.out.println("\n>> Error: El radio está APAGADO. Por favor enciendalo primero");
                        }
                        break;

                    case 3:
                        if (radio.estaEncendido()) {
                            radio.avanzarFrecuencia();
                            System.out.println("\n>> Avanzado a la siguiente frecuencia");
                            mostrarEstadoActual(radio);
                        } else {
                            System.out.println("\n>> Error: El radio esta APAGADO. Por favor enciendalo primero");
                        }
                        break;

                    case 4:
                        if (radio.estaEncendido()) {
                            System.out.print("Ingrese número de botón (1-12): ");
                            int botonGuardar = scanner.nextInt();
                            scanner.nextLine(); 

                            if (radio.guardarEnBoton(botonGuardar)) {
                                System.out.println("\n>> Guardado " + radio.obtenerBanda() + " " +
                                        radio.obtenerFrecuencia() + " en boton " + botonGuardar);
                            } else {
                                System.out.println("\n>> Error: Numero de boton inválido (debe ser 1-12)");
                            }
                        } else {
                            System.out.println("\n>> Error: El radio esta APAGADO. Por favor enciendalo primero");
                        }
                        break;

                    case 5:
                        if (radio.estaEncendido()) {
                            System.out.print("Ingrese numero de boton (1-12): ");
                            int botonSeleccionar = scanner.nextInt();
                            scanner.nextLine(); 

                            if (radio.seleccionarBoton(botonSeleccionar)) {
                                System.out.println("\n>> Sintonizado a emisora del boton " + botonSeleccionar);
                                mostrarEstadoActual(radio);
                            } else {
                                double frecGuardada = radio.obtenerFrecuenciaBoton(botonSeleccionar);
                                if (frecGuardada == -1) {
                                    System.out.println("\n>> Error: No hay emisora guardada en boton " + botonSeleccionar);
                                } else {
                                    System.out.println("\n>> Error: NNumero de boton inválido (debe ser 1-12)");
                                }
                            }
                        } else {
                            System.out.println("\n>> Error: El radio esta APAGADO. Por favor enciendalo primero");
                        }
                        break;

                    case 6:
                        radio.apagar();
                        System.out.println("\n>> El radio esta APAGADO");
                        break;

                    case 7:
                        mostrarPresintonias(radio);
                        break;

                    case 8:
                        System.out.println("\n>> Programa terminado");
                        salir = true;
                        break;

                    default:
                        System.out.println("\n>> Opción invalida. Por favor intente de nuevo");
                }

            } catch (Exception e) {
                System.out.println("\n>> Entrada invalida. Por favor ingrese un numero");
                scanner.nextLine(); 
            }

            System.out.println(); 
        }

        scanner.close();
    }

    //Opciones del menu principal
    private static void mostrarMenu() {
        System.out.println("---------------------------------");
        System.out.println("1. Encender el radio");
        System.out.println("2. Cambiar banda (AM/FM)");
        System.out.println("3. Avanzar frecuencia");
        System.out.println("4. Guardar emisora en botón");
        System.out.println("5. Seleccionar emisora de botón");
        System.out.println("6. Apagar el radio");
        System.out.println("7. Ver presintonías guardadas");
        System.out.println("8. Salir");
        System.out.println("---------------------------------");
    }

    /**
     * @param radio la instancia del radio (muestra la instancia acual)
     */
    private static void mostrarEstadoActual(IRadio radio) {
        if (radio.estaEncendido()) {
            System.out.println("Estado: ENCENDIDO | Banda: " + radio.obtenerBanda() +
                    " | Frecuencia: " + radio.obtenerFrecuencia());
        } else {
            System.out.println("Estado: APAGADO");
        }
    }

    /**
     * Muestra todas las presintonías guardadas
     * @param radio la instancia del radio
     */
    private static void mostrarPresintonias(IRadio radio) {
        System.out.println("\n=== PRESINTONÍAS GUARDADAS ===");
        boolean tienePresintonias = false;

        for (int i = 1; i <= 12; i++) {
            double frec = radio.obtenerFrecuenciaBoton(i);
            if (frec != -1) {
                tienePresintonias = true;
                String banda = (frec >= 530 && frec <= 1610) ? "AM" : "FM";
                System.out.println("Botón " + i + ": " + banda + " " + frec);
            }
        }

        if (!tienePresintonias) {
            System.out.println("No hay emisoras guardadas aún.");
        }
        System.out.println("==============================");
    }
}
