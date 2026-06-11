import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        /*
         Operaciones de Lectura

        Crea un programa que pida al usuario que ingrese por teclado dos números enteros y
        realice las siguientes operaciones con ellos: suma, resta, multiplicación y división.
        Muestra por pantalla/consola los resultados de cada operación con un mensaje amigable para el usuario.
        Extra:
        ¿Qué sucede si como segundo número de una división se ingresa 0?
        Con lo que sabes o has aprendido hasta ahora… ¿De qué manera tratarías de evitar ésta situación?
         */
        int numero1, numero2;
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el primer número: ");
        numero1 = sc.nextInt();

        System.out.println("Introduce el segundo número: ");
        numero2 = sc.nextInt();

        System.out.println(numero1 + " + " + numero2 + " = " + suma(numero1, numero2) );
        System.out.println(numero1 + " - " + numero2 + " = " + resta(numero1, numero2) );
        System.out.println(numero1 + " x " + numero2 + " = " + multiplica(numero1, numero2) );
        if(numero2 == 0) {
            System.out.println("No se puede dividir por 0");
        }else{
            System.out.println(numero1 + " / " + numero2 + " = " + divide(numero1, numero2) );
        }
        sc.close();
    }

    private static int suma(int n1, int n2) {
        return n1 + n2;
    }

    private static int resta(int n1, int n2) {
        return n1 - n2;
    }

    private static int multiplica(int n1, int n2) {
        return n1 * n2;
    }

    private static double divide(int n1, int n2) {
        return (double) n1 / n2;
    }
}
