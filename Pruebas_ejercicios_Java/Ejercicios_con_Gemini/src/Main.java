import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

int numero;
int numero_2;
int total;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduzca número");
        numero = scanner.nextInt();
        System.out.println("Introduzca otro número. Lo sumaré con el " + numero );
        numero_2 = scanner.nextInt();
        total = numero + numero_2;
        System.out.println("El total de " + numero + " + " + numero_2 + " es igual a " + total);

        scanner.close();
    }
}