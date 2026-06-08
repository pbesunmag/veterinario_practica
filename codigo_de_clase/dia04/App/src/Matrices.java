public class Matrices {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[][] notas = {
                {4, 7, 9},
                {7, 8, 10},
                {6, 5, 4}
        };

        int suma;
        // Imprimir la media de las valoraciones de cada alumno
        for (int i = 0; i < notas.length; i++) {
            // en cada iteración recorro un alumno
            suma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                // // en cada iteración recorro las valoraciones de un alumno
                suma += notas[i][j];
            }
            System.out.println("La nota media del alumno " + (i+1) + " es " + (suma / notas[i].length));
        }

        // Recorro con for each
        /*
        for(int[] alumno: notas) {
            for(int nota:  alumno) {
                // imprimo sin salto de linea
                System.out.print(nota + "\t");
            }
            // Salto de linea
            System.out.println();
        }
         */

        System.out.println();

        // Recorro con un for
        //System.out.println(notas[0][0]);
        //System.out.println(numeros[1]);
        /*
        for (int i = 0; i < notas.length ; i++) {
            // notas[i];
            for (int j = 0; j < notas[i].length; j++  ) {
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();
        }

        */
    }
}
