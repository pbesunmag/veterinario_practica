import java.util.Scanner;

public class InputUsuario {
    public static void main(String[] args) {
        // Creo uno scanner
        Scanner input = new Scanner(System.in);
        int numero;
        String nombre;

        System.out.println("Ingrese el nombre del usuario:");
        nombre = input.nextLine();
        System.out.println("Hola " + nombre);

        System.out.println("Dame un número intero:");
        numero = input.nextInt();
        System.out.println("El número ingresado es: " + numero);

        // cerrar scanner
        input.close();
    }
}
