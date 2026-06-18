import java.util.Scanner;

public class Main {
    static void main() {
        String[][] asientos = new String[5][5];
        Scanner texto = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                asientos[i][j] = "\uD83D\uDCBA";
            }
        }
        boolean continuar = true;
        while (continuar) {
            mostrarTeatro(asientos);

            System.out.println("---Bienvenido al teatro---");
            System.out.println("¿Dónde desea sentarse? Indique la fila(0-4)");
            int fila = texto.nextInt();
            System.out.println("Ahora indique la columna (0-4)");
            int columna = texto.nextInt();
            if (fila <= -1 || fila > 5 || columna <= -1 || columna > 5) {
                System.out.println("Lo sentimos, no disponemos de ese asiento");
                continue;
            }

            if (asientos[fila][columna].equals("\uD83D\uDCBA")) {
                asientos[fila][columna] = "❌";
                System.out.println
                        ("Ha elejido el asiento de la fila " + fila +
                                " columna " + columna + ". Disfrute de la función");

            } else {
                System.out.println("Lo sentimos. El asiento ya está ocupado. Seleccione otro.");
            }
            System.out.println("¿Desea realizar alguna reserva más? (si/no)");
            String respuesta = texto.next();
            if (respuesta.equalsIgnoreCase("no")) {
                continuar = false;
            }

        }

    }


    private static void mostrarTeatro(String[][] asientos) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(asientos[i][j] + "\t");

            }
            System.out.println();

        }
    }
}