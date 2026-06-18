public class finanzas_Microteatro {
    static void main() {


        double salario = calcularRecaudacion(15, 6.5);
        int actores = 4;
        System.out.println(salario / actores);
    }

    public static double calcularRecaudacion (int asistentes, double precioEntrada){
        return asistentes * precioEntrada;

    }
}


