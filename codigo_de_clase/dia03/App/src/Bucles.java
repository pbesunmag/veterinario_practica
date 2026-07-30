import java.util.Scanner;

public class Bucles {
    public static void main(String[] args) {
        /*************** do-while ***************/
        // Pedir al usuario un número intero hasta que el usuario no ponga 0
        int numero;
        Scanner sc = new Scanner(System.in);

        do {
            // el código se ejecuta por lo menos una vez
            System.out.println("Digite um numero intero (0 para salir): ");
            numero = sc.nextInt();
        } while (numero != 0); // salgo del bucle cuando la condición es falsa

        System.out.println("Estoy fuera del bucle");

        sc.close();

        /*************** while-do ***************/
        int contador = 1;

        while (contador <= 5) {
            System.out.println(contador);
            contador++; // incremento el contador (si no lo pongo: BUCLE INFINITO)
        }


        /*************** Bucle FOR ***************/

        // Quiero salir al 5
        /*
        for (int i = 1; i <= 10; i++) {
            System.out.println("Valor del contador: " + i);
            if(i==5){
                // quiero salir del bucle
                break;
            }
        }
        */

        // No quero imprimir 5
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                // Cuando i vale 5, salto a la iteración siguente
                // y no ejecuto el codigo del bloque que está abajo, en este caso
                // el sout
                continue;
            }
            System.out.println("Valor del contador: " + i);
        }
    }
}
