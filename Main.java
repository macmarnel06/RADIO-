import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Radio radio = new RadioCarro(); 
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1 Prender radio");
            System.out.println("2 Apagar radio");
            System.out.println("3 Cambiar a FM");
            System.out.println("4 Cambiar a AM");
            System.out.println("5 Avanzar estacion");
            System.out.println("6 Guardar estacion");
            System.out.println("7 Cargar estacion");
            System.out.println("0 Salir");

            opcion = sc.nextInt();

            if (opcion == 1) radio.prenderRadio();
            if (opcion == 2) radio.apagarRadio();
            if (opcion == 3) radio.cambiarFM();
            if (opcion == 4) radio.cambiarAM();

            if (opcion == 5) {
                radio.avanzarEstacion();
                System.out.println(((RadioCarro) radio).getEstacion());
            }

            if (opcion == 6) radio.guardarEstacion(sc.nextInt());

            if (opcion == 7) {
                radio.cargaEstacion(sc.nextInt());
                System.out.println(((RadioCarro) radio).getEstacion());
            }

        } while (opcion != 0);

        sc.close();
    }
}