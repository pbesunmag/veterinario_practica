public class sobrecarga_figuras {
public static double calcularArea (double lado){
    return lado * lado;
}

public static double calcularArea (double base, double altura){
    return base * altura;

}

    static void main() {
        System.out.println("El area del cuadraro es " + calcularArea(5.3));
        System.out.println("El area del rectangulo es " + calcularArea(6.5,1.9));
    }
}