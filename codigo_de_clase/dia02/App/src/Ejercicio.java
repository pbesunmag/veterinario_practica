public class Ejercicio {
    public static void main(String[] args) {
        // Ejercicio cambiar el valor de dos variables
        int num1 = 10;
        int num2 = 20;
        // guardo el valor de num1 en aux para no perderlo
        int aux = num1;

        System.out.println("ANTES - num1=" + num1 + " num2=" + num2);

        // Hago el cambio
        num1 = num2;
        num2 = aux;

        System.out.println("DESPUES - num1=" + num1 + " num2=" + num2);

    }
}
