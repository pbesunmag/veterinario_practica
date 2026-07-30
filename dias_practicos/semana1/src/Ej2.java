public class Ej2 {
    public static void main(String[] args) {
        /*
            Tipos de Datos

            a) Crea un programa que declare una variable para cada uno de los siguientes tipos de datos: int, double, boolean y String.
            Asigna un valor a cada variable y muestra su contenido en la consola.
            b) Ahora, asigna valores que no correspondan al tipo de dato.
            Por ejemplo, un int en un String o un String en un double…

            ¿Qué sucede con el programa?
            ¿Se produce algún error?
            ¿En qué situaciones se genera error y en cuáles no?
            Justificar el por qué de cada caso.
         */

        int numero = 1;
        double salario = 2000.10;
        boolean bandera;
        bandera = true;
        String nombre = "Stefano";

        // numero = "10"; // ERROR
        // bandera = 0; // ERROR
        // nombre = 10; // ERROR
        // numero = salario; // ERROR

        System.out.println(numero);
        System.out.println(salario);
        System.out.println(bandera);
        System.out.println(nombre);
    }
}
