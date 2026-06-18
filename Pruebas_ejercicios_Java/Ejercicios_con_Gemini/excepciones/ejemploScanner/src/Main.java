import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opt = 0;
        boolean salirBucle = false;

        do {
            System.out.println("\nMenu:");
            System.out.println("0. Salir");
            System.out.println("1. Saludo IT");
            System.out.println("2. Saludo ES");

            try {
                opt = sc.nextInt();
            }catch(Exception e) {
                System.out.println("Valor no válido. Utiliza las opciones del menu");
                sc.nextLine();
                continue;
            }

            switch (opt) {
                case 0:
                    System.out.println("Saliendo del programa");
                    salirBucle = true;
                    break;
                case 1:
                    System.out.println("Ciao!");
                    break;
                case 2:
                    System.out.println("Hola!");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        } while (!salirBucle);
        sc.close();


    }
}
