import java.util.Random;

public class Main {

    public static void main(String[] args) {
        generarQuinielaProbabilidad(14); // Generará 14 resultados
    }

    // Dejamos claro que 'numResultados' es la cantidad de vueltas que dará el bucle
    private static void generarQuinielaProbabilidad(int numResultados) {
        Random azar = new Random();

        for (int i = 1; i <= numResultados; i++) {
            int opcion = azar.nextInt(10); // Genera del 0 al 9 (10 opciones)
            String quiniela = ""; // Creamos la variable de texto aquí dentro

            // Tu lógica de asignación por probabilidad por fin limpia:
            switch (opcion) {
                case 0: case 1: case 2: case 3: case 4: case 5:
                    quiniela = "1"; // 60% de probabilidad (del 0 al 5)
                    break;
                case 6: case 7: case 8:
                    quiniela = "X"; // 30% de probabilidad (6, 7 y 8)
                    break;
                case 9:
                    quiniela = "2"; // 10% de probabilidad (el 9)
                    break;
            }

            // Imprimimos usando la variable de texto correcta
            System.out.println("Resultado " + i + ": " + quiniela);
        }
    }
}