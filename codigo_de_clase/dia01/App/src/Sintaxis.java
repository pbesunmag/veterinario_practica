public class Sintaxis {
    public static void main(String[] args) {

        // defino una variable de tipo int
        int numeroDeHijos; // lower camel case
        int NumeroDeHijos; // camel case
        int numero_de_hijos; // snake case

        // asignación
        numeroDeHijos = 2;

        System.out.println(numeroDeHijos);

        // defino una variable de tipo float para guardar una altura en metros
        float altura = 1.86f;

        // defino una variable de tipo char para guardar el género de una persona M/F/O
        // Comilla simple para char
        char genero = 'M';

        int num1 = 12;
        int num2 = 12;

        System.out.println(num1 == num2); // comparación -> TRUE

        String nombre = "Stefano";
        String apellido = "Peraldini";
        int peso;
        String pesoComoString = "84";

        // convierto un intero string en int
        peso = Integer.parseInt(pesoComoString) ;

        System.out.println( nombre.toUpperCase() + " " + apellido.toLowerCase() +  " " + peso + "kg" );

        String s1 = new String("Hola");
        String s2 = new String("Hola");

        System.out.println(s1 == s2); // false
        System.out.println(s1.equals(s2)); // true

        String s3 = s1;

        System.out.println(s1 == s3); // true

        double numeroDecimal = 3.14;
        int numeroTruncado = (int) numeroDecimal; // Conversión manual

        System.out.println(numeroTruncado);

        Integer numeroIntero = 1;
        System.out.println(numeroIntero);

    }
}
