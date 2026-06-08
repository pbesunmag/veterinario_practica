import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        char continuar = 'N';

        do{
            while (true) {
                System.out.println("--- CALCULADORA DE ENTEROS ---");
                System.out.println("1. Sumar");
                System.out.println("2. Restar");
                System.out.println("3. Multiplicar");
                System.out.println("4. Dividir");
                System.out.print("Selecciona una opción (1-4): ");

                opcion = teclado.nextInt();
                if (opcion >= 1 && opcion <= 4) {
                    break;
                }
                System.out.println("Opción no válida. Por favor, introduce un número del 1 al 4.");
            }

            System.out.print("Introduce el primer número entero: ");
            int num1 = teclado.nextInt();
            System.out.print("Introduce el segundo número entero: ");
            int num2 = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Resultado: " + num1 + " + " + num2 + " = " + (num1 + num2));
                    break;
                case 2:
                    System.out.println("Resultado: " + num1 + " - " + num2 + " = " + (num1 - num2));
                    break;
                case 3:
                    System.out.println("Resultado: " + num1 + " * " + num2 + " = " + (num1 * num2));
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: No se puede dividir entre cero.");
                    } else {
                        System.out.println("Resultado: " + num1 + " / " + num2 + " = " + (num1 / num2));
                        System.out.println("Residuo: " + (num1 % num2));
                    }
                    break;
            }

            System.out.println("Cálculo realizado con éxito.");
            System.out.println("Presione S para continuar o cualquier otra tecla para salir.");
            continuar = teclado.next().charAt(0);;

        }while(Character.toUpperCase(continuar) == 'S');

        teclado.close();
    }
}
