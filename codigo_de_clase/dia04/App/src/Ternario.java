public class Ternario {
    public static void main(String[] args) {
        int numero = 11;
        int numeroPedidos = 11;
        float temperatura = 10f;
        String mensaje;

        if(numero % 2 == 0) {
            System.out.println("El número es par");
        }else {
            System.out.println("El número es impar");
        }

        /****** Operador ternario *****/
        // (condicion) ? "condición verdadera" : "condición falsa"
        System.out.println( (numero % 2 == 0) ? "El número es par" : "El número es impar" );

        System.out.println("Hay " + numeroPedidos + ((numeroPedidos == 1) ? " pedido" : " pedidos"));

        /*
        if(temperatura >=28) {
            mensaje = "Necesito encender el aire acondicionado";
        }else{
            mensaje = "No necesito encender el aire acondicionado";
        }
        */

        mensaje = (temperatura >=28) ? "Necesito encender el aire acondicionado" : "No necesito encender el aire acondicionado";

        System.out.println(mensaje);

    }
}