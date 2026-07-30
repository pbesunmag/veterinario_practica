public class Piramide {
    public static void main(String[] args) {
        /* ################
         * ## Pirámide 1 ##
         * ################
         *
         * Utiliza el bucle "for" para crear las siguiente figura con asteriscos (*). Debe existir
         * una variable que permita modificar la altura de la pirámide. Para el ejemplo expuesto a
         * continuación se ha tomado como referencia una altura de 4:
         *
         * - Figura 1:
         *
         *      😁
         *      😁😁
         *      😁😁😁
         *      😁😁😁😁
         */
        //System.out.println("😀");
        int altura = 4;

        for (int i = 1; i <= altura; i++) {
            //System.out.println(i);
            System.out.println("😀".repeat(i));
        }

        System.out.println();

        for (int i = 1; i <= altura; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("😀");
            }
            // Salto de linea entre las plantas de la pirámide
            System.out.println();
        }

        System.out.println();

        /**
         * ################
         * ## Pirámide 2 ##
         * ################
         *
         * Crea una función que reciba una altura y dibuje una figura
         * como la que sigue:
         *
         *    1
         *    22
         *    333
         *    4444
         *    55555
         *
         */

        for (int i = 1; i <= altura; i++) {
            System.out.println(Integer.toString(i).repeat(i));
        }

        System.out.println();

        for (int i = 1; i <= altura; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println();



        /**
         * ################
         * ## Pirámide 3 ##
         * ################
         *
         * Crea una función que reciba una altura y dibuje una figura
         * como la que sigue:
         *
         *    1
         *    12
         *    123
         *    1234
         *    12345
         *
         */
        for (int i = 1; i <= altura; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        String linea = "";
        for (int i=1; i<altura+1; i++){
            linea += i;
            System.out.println(linea);
        }

    }
}
