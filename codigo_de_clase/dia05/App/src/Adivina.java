public class Adivina {
    public static void main(String[] args) {
        Integer n1 = 128;
        Integer n2 = 128;
        /*
            El comportamiento observado se debe a la forma en que Java maneja las instancias de la clase Integer con valores pequeños
            (entre -128 y 127) mediante un pool de objetos enteros precreados, pero utiliza instancias separadas para valores mayores.
        */
        //System.out.println(n1.equals(n2));
        System.out.println(n1==n2);
    }
}
