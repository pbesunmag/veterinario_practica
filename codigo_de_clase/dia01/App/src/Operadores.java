public class Operadores {
    public static void main(String[] args) {
        /*************** Operadores Aritméticos ***************/
        int suma = 3+5;
        System.out.println("Suma: " + suma); // "Suma: 8"
        System.out.println(1+9); // 10
        System.out.println(11%2); //1

        /*************** Operadores Asignación ***************/
        suma += 10; // suma = suma + 10
        System.out.println(suma);
        int numero = 5;
        System.out.println("Numero: " + (numero + 1)); // 6
        System.out.println(numero++); // 5 (imprime numero y luego lo incrementa)
        System.out.println(numero); //6

        /*************** Operadores Relacionales ***************/
        boolean esMayor = 18 > 18;
        // >= <= == > <
        System.out.println(esMayor);

        /*************** Operadores Lógicos ***************/
        boolean tienesPermisos = false;
        System.out.println(!tienesPermisos); // imprimo la negación de tienesPermisos
        tienesPermisos = !tienesPermisos; //true
        System.out.println(tienesPermisos); // imprimo tienesPermisos

        //AND (&&)
        //OR (||)
        /***********************************************
         *      Tabla de verdad - Álgebra de Boole     *
         ***********************************************
         * |   A   |   B   | A AND B | A OR B | NOT A
         * |-------|-------|---------|--------|-------
         * | false | false |  false  |  false | true
         * | false | true  |  false  |  true  | true
         * | true  | false |  false  |  true  | false
         * | true  | true  |  true   |  true  | false
         **********************************************/
        boolean resultado = true && true && false; // false
        System.out.println(resultado);
        resultado = true || false || false; // true
        System.out.println(resultado);
        resultado = !true || false || false; // false
        System.out.println(resultado);

        /*************** Costantes ***************/
        final int NUM_MAX_INTENTOS = 3;
        //NUM_MAX_INTENTOS = 4; // ERROR si cambio el valor
    }
}
