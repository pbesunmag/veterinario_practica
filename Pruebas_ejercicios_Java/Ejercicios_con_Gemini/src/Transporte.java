public class Transporte {
    String matricula;
    String modelo;
    int combustible;

    void arrancar() {
        System.out.println("El coche " + modelo + " acaba de arrancar.");
        combustible = combustible - 5;
        if (combustible <= 0 || combustible <= 0) {
            System.out.println("El coche " + modelo +  " se quedó sin combustible");
        }
    }

    void datos(String matricula, String modelo, int combustible) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.combustible = combustible;
    }
}
