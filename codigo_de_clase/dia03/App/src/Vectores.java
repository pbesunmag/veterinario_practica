public class Vectores {
    public static void main(String[] args) {
        // Definir un vector de 3 elementos interos
        int[] numeros = new int[3];

        // guardar los valores 3,5,7 en este orden
        numeros[0] = 3;
        numeros[1] = 5;
        numeros[2] = 7;

        // ERROR?
        //System.out.println(numeros[-1]); // ERROR

        // Quiero imprimir el valor en la segunda posición
        //System.out.println(numeros[1]);

        // En la primera?
        //System.out.println(numeros[0]);

        // Longitud de un vector
        //System.out.println(numeros.length);

        // Ultima?
        //System.out.println(numeros[2]);
        //int ultimaPosicion = numeros.length-1;
        //System.out.println(numeros[ultimaPosicion]);


        int[] vector = {12,2,55}; // esto crea un vector de interos de 3 elementos

        // como recorrer un vector?
        /*
        for (int i = 0; i <= vector.length-1; i++) {
            //System.out.println(i);
            System.out.println(vector[i]);
        }

        */

        // Encontrar el numero más alto en el vector {12,2,55}
        int mayor = vector[0];
        for (int i = 1; i <= vector.length-1; i++) {
            if(vector[i]>mayor){
                mayor = vector[i];
            }
        }
        System.out.println("El número mayor del vector es: " + mayor);

        // Calcular la media de los números
        int suma = 0;
        for (int i = 0; i <= vector.length-1; i++) {
            suma += vector[i];
        }
        System.out.println("La media es: " + (suma / vector.length));

        /*
        System.out.println("");

        String[] familia = {"Stefano", "Noemi", "Alba", "Leo"};
        for (int i = 0; i < familia.length; i++) {
            System.out.println(familia[i]);
        }

       */

        float[] temperaturas = {13.4f, 11f, 20f, 30f };
        // for each
        for(float temp: temperaturas){
            System.out.println(temp);
        }
        for(int i=0; i<temperaturas.length; i++){
            System.out.println("Temeratura (" +  (i+1) + ") : " + temperaturas[i]);
        }
    }
}
