import java.util.Random;

public class Quiniela {
    public static void main(String[] args) {

        /**
         * Crea una función que imprima X resultados aleatorios de una
         * quiniela 1 X 2. Ejemplo, si le decimos que imprima 14 resultados:
         *
         *      Resultado 1: 1
         *      Resultado 2: X
         *      Resultado 3: 2
         *      (...)
         *      Resultado 14: 2
         *
         */
        //generaQuiniela(5);
        //generaQuinielaConProbabilidad(20);
        generaQuinielaConProbabilidadIf(20);

        /**
         * Crea una función que imprima X resultados aleatorios de una
         * quiniela 1 X 2 con la probabilidad de que salga el 1 sea del 60%, la de la X del 30% y la del 2 del 10%
         * Ejemplo, si le decimos que imprima 14 resultados:
         *      Resultado 1: 1
         *      Resultado 2: X
         *      Resultado 3: 2
         *      (...)
         *      Resultado 14: 2
         *
         */
    }

    private static void generaQuinielaConProbabilidadIf(int resultados) {
        Random random = new Random();
        int aleatorio;
        String res = "";
        for (int i = 1; i <= resultados; i++) {
            aleatorio = random.nextInt(10); // 0-9
            if (aleatorio < 6) {
                // Aqui entro si sale 0 1 2 3 4 5
                // 60%
                res = "1";
            }else if (aleatorio < 9) {
                // Aqui entro si sale 6 7 8
                // 30%
                res = "X";
            }else{
                // Aqui entro si sale 9
                // 10%
                res = "2";
            }

            System.out.println("Resultado " + i + ": " + res);
        }
    }

    private static void generaQuinielaConProbabilidad(int resultados) {
        Random random = new Random();
        int aleatorio;
        String res = "";
        for (int i = 1; i <= resultados; i++) {
            aleatorio = random.nextInt(10); // 0-9
            switch (aleatorio) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    // 60%
                    res = "1";
                    break;
                case 6:
                case 7:
                case 8:
                    // 30%
                    res = "X";
                    break;
                case 9:
                    // 10%
                    res = "2";
                    break;
            }
            System.out.println("Resultado " + i + ": " + res);
        }
    }

    private static void generaQuiniela(int resultados) {
        Random aleatorio = new Random();
        int n;
        String res;
        for (int i = 1; i <= resultados; i++) {
            // generar de forma random X 1 2
            n = aleatorio.nextInt(3); // 0 1 2
            if (n == 0) {
                res = "X";
            }else{
                res = Integer.toString(n);
            }
            System.out.println("Resultado " + i + ": " + res);

            //System.out.println("Resultado " + i + ": " + (n==0 ? "X" : n));
        }
        System.out.println();
    }
}
