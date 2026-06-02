public class Funciones {
    public static void main(String[] args) {
        // llamada a la funcion/método
        mensaje();
        mensaje();
        mensaje();
        /*
        System.out.println("¡Hola mundo!");
        // más código
        System.out.println("¡Hola mundo!");
        // más código
        System.out.println("¡Hola mundo!");
         */
        String nombreUsuario;
        nombreUsuario = "Mayra";
        saludar("Stefano");
        saludar(nombreUsuario);

        imprimirPersona("Ana", "Fernandez", 40);
        //imprimirPersona("Fernandez", "Ana", 40 );

        int resultado = suma(1, 2); // 3
        System.out.println("El resultado de la suma es: " + resultado);
        resultado = suma(1, 2, 3); // 6
        System.out.println("El resultado de la suma es: " + resultado);

        System.out.println(datosPersona("Leo", "Peraldini", 8));

        System.out.println(cuadrado(5));
        System.out.println(cuadrado(2));
        System.out.println(cuadrado(10));

        System.out.println(isPar(100)); // true
        System.out.println(isPar(101)); // false

    }

    private static String datosPersona(String nombre, String apellido, int edad) {
        return "Nombre=" + nombre + " " + " Apellido=" + apellido + " " + edad;
    }

    private static void imprimirPersona(String nombre, String apellido, int edad) {
        System.out.println("Nombre=" + nombre + " " + " Apellido=" + apellido + " " + edad);
    }

    private static int suma(int a, int b) {
        int resultado = a + b;
        return resultado;
        //System.out.println("suma!");
        //return a + b;
    }

    private static int suma(int a, int b, int c) {
        return a + b + c;
    }

    private static void saludar(String nombre) {
        System.out.println("Hola " +  nombre);
    }

    private static void mensaje() {
        System.out.println("¡Hola mundo!");
    }

    // Implementar una función que devuelve el cuadrado de un numero.
    private static int cuadrado(int numero){
        return numero * numero;
    }

    // Implementar una función que detecta un numero par
    private static boolean isPar(int numero){
        return numero % 2 == 0;
    }
}
