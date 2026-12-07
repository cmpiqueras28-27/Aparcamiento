import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int[][] parking = new int[3][5];
        Scanner sc = new Scanner(System.in);

        leerEstadoPlazas(sc, parking);

        sc.close();
    }

    public static void leerEstadoPlazas(Scanner sc, int[][] parking) {
        for (int planta = 0; planta < parking.length; planta++) {
            System.out.println("--- Planta " + (planta + 1) + " ---");
            for (int plaza = 0; plaza < parking[planta].length; plaza++) {
                int estado;
                do {
                    System.out.print("Plaza " + (plaza + 1) + " (0 = libre, 1 = ocupada): ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Entrada no válida. Introduce 0 o 1: ");
                        sc.next();
                    }
                    estado = sc.nextInt();
                    if (estado != 0 && estado != 1) {
                        System.out.println("Valor incorrecto. Solo se admite 0 o 1.");
                    }
                } while (estado != 0 && estado != 1);

                parking[planta][plaza] = estado;
            }
        }
    }
}