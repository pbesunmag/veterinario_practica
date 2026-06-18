public class Main {
    static void main() {
        Vehículo mazdaPol = new Vehículo("GenericMotors");
        Coche miCoche = new Coche("Mazda");
        Vehículo cocheMisterio = new Coche("Toyota");

        System.out.println("--- Probando vehículo ---");
        mazdaPol.conducir();

        System.out.println("--- Probando el coche ---");
        miCoche.conducir();
        cocheMisterio.conducir();
    }
}