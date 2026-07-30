import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Explorando la clase utilitaria Math
        System.out.println("ABS");
        System.out.println(Math.abs(-12));
        System.out.println(Math.abs(12));

        System.out.println("POW");
        System.out.println("2^3 = " + Math.pow(2,3));

        int[] numeros = {2,44,1,77,56};
        //Arrays.sort(numeros); // este método modifica el mismo vector
        for (int numero: numeros) {
            System.out.println(numero);
        }
        // i+1 o i++
        System.out.println();
        for (int numero: Arrays.copyOf(numeros, 2)) {
            System.out.println(numero);
        }

        System.out.println();
        for (int numero: Arrays.copyOfRange(numeros,1,numeros.length-1)) {
            System.out.println(numero);
        }

        // {2,44,1,77,56}
        System.out.println();
        for (int i = 0; i < (numeros.length -1); i++) {
            //System.out.println(numeros[i]);
            for (int j = i+1; j < numeros.length; j++) {
                //System.out.print(numeros[j] + " ");
                if(numeros[j] > numeros[i] ) {
                    int tmp = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = tmp;
                }
            }
            //System.out.println();
        }
        System.out.println();
        for (int numero: numeros) {
            System.out.print(numero + " ");
        }

        System.out.println();

        // Uso de la clase utilitaria
        // MiClaseUtilitaria micl = new MiClaseUtilitaria(); // ERROR
        System.out.println("2 + 4 = " + MiClaseUtilitaria.suma(2,4));
        System.out.println("2 - 4 = " + MiClaseUtilitaria.resta(2,4));

        // Ejemplo output: 2026-06-16T10:43:49.403055237 - INFO - Esto es un log de tipo info
        MiClaseUtilitaria.miLog(TipoLog.INFO, "Esto es un log de tipo info");
        MiClaseUtilitaria.miLog(TipoLog.ERROR, "Esto es un log de tipo error");
        MiClaseUtilitaria.miLog(TipoLog.WARNING, "Tienes que estudiar Java!!!");

        System.out.println("Area del circulo radio 2 = " + MiClaseUtilitaria.calcularAreaCirculo(2));
    }
}
