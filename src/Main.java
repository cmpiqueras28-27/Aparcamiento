import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int[][] parking = new int[3][5];
        Scanner sc = new Scanner(System.in);

        leerEstadoPlazas(sc, parking);
        mostrarInformePorPlanta(parking);
        mostrarResumenGeneral(parking);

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

    public static void mostrarInformePorPlanta(int[][] parking) {
        System.out.println("\n=== INFORME POR PLANTA ===");
        for (int planta = 0; planta < parking.length; planta++) {
            int libresPlanta = 0;
            System.out.print("Planta " + (planta + 1) + ": ");
            for (int plaza = 0; plaza < parking[planta].length; plaza++) {
                if (parking[planta][plaza] == 0) {
                    libresPlanta++;
                    System.out.print("[L] ");
                } else {
                    System.out.print("[O] ");
                }
            }
            System.out.println("-> Libres: " + libresPlanta);
        }
    }
    public static void mostrarResumenGeneral(int[][] parking) {
        int totalLibres = 0;
        int totalOcupadas = 0;
        int maxLibres = -1;
        String plantasMasLibres = "";

        for (int planta = 0; planta < parking.length; planta++) {
            int libresPlanta = 0;
            for (int plaza = 0; plaza < parking[planta].length; plaza++) {
                if (parking[planta][plaza] == 0) {
                    libresPlanta++;
                    totalLibres++;
                } else {
                    totalOcupadas++;
                }
            }

            if (libresPlanta > maxLibres) {
                maxLibres = libresPlanta;
                plantasMasLibres = "Planta " + (planta + 1);
            } else if (libresPlanta == maxLibres) {
                plantasMasLibres += ", Planta " + (planta + 1);
            }
        }

        System.out.println("\n=== RESUMEN GENERAL ===");
        System.out.println("Total plazas libres: " + totalLibres);
        System.out.println("Total plazas ocupadas: " + totalOcupadas);
        System.out.println("Planta con más plazas libres: " + plantasMasLibres + " (" + maxLibres + " libres)");

        System.out.println("Prueba para revertir");
    }

}