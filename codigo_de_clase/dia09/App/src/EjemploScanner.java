import java.util.Scanner;

public class EjemploScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opt = 0;
        boolean salirDelBucle = false;

        do {
            System.out.println("\nMenu:");
            System.out.println("0. Salir");
            System.out.println("1. Saludo IT");
            System.out.println("2. Saludo ES");

            try {
                opt = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Valor no valido, tienes que especificar un número");
                sc.nextLine(); // limpio scanner
                // salto a la iteración siguiente
                // sin ejecutar el código abajo (switch)
                continue;
            }

            switch (opt) {
                case 0:
                    System.out.println("¡Adiós!");
                    salirDelBucle = true;
                    break;
                case 1:
                    System.out.println("Ciao!");
                    break;
                case 2:
                    System.out.println("¡Hola!");
                    break;
                default:
                    System.out.println("Opción no valida");
            }
        } while (!salirDelBucle);

        sc.close();
    }
}
