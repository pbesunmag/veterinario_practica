import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        /*
            Sintaxis básica
            a) Escribe un programa en Java que muestre por pantalla un mensaje de bienvenida a un usuario.
                Por ejemplo: “Hola, bienvenido al sistema”.
            b) Una vez lograda esta primera parte, permite que se almacene el nombre del usuario en una variable
                y se muestre el mismo en el mensaje. Por ejemplo: “Hola Eduardo, bienvenido al sistema”.
        */
        String usuario;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese su nombre:");
        usuario = sc.nextLine();

        String mensaje = saludo(usuario);

        System.out.println(mensaje);

        sc.close();
    }

    private static String saludo(String nombre) {
        if(!nombre.isBlank()) {
            return "Hola " + nombre + ", bienvenido al sistema";
        }
        return "El nombre no era valido";
    }
}
