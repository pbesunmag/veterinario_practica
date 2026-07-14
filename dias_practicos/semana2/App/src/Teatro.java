import java.util.Scanner;

public class Teatro {
    public static void main(String[] args) {
        System.out.println("- - - - Bienvenido al sistema de anfiteatros- - - -");
        char[][] asientos = new char[5][5];
        int fila, asiento, opcion;
        boolean salir = false;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Inicializando asientos....");
        for (int f = 0; f < asientos.length; f++) {
            for (int c = 0; c < asientos[0].length; c++) {
                asientos[f][c] = 'O';
            }
        }

        dibujarMapa(asientos);

        while (!salir) {
            System.out.println("Ingrese la fila. Valor entre 1 y 5");
            fila = teclado.nextInt();

            System.out.println("Ingrese el asiento. Valor entre 1 y 5");
            asiento = teclado.nextInt();

            // transformo para trabajar en los indices de la matriz
            fila--;
            asiento--;

            if (fila >= 0 && fila <= 4) {
                if (asiento >= 0 && asiento <= 4) {
                    if (asientos[fila][asiento] == 'O') {
                        asientos[fila][asiento] = 'X';
                        System.out.println("Asiento asignado correctamente");
                    } else {
                        System.out.println("Asiento ocupado, por favor elija otro");
                    }
                } else {
                    System.out.println("El asiento ingresado no es válido. Ingrese un valor entre 1 y 5");
                }
            } else {
                System.out.println("La fila no es valida. Ingrese un número entre 1 y 5");
            }

            System.out.println("¿Desea continuar? (1 = Sí / otro número = No)");
            opcion = teclado.nextInt();
            if (opcion != 1) {
                salir = true;
            }
            dibujarMapa(asientos);
        }
    }

    public static void dibujarMapa(char[][] asientos) {
        for (int f = 0; f < 5; f++) {
            System.out.print((f+1) + " ");
            for (int c = 0; c < 5; c++) {
                System.out.print("[" + asientos[f][c] + "]");
            }
            System.out.println();
        }
    }
}
