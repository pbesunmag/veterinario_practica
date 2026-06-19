import java.time.Year;

public class Camioneta extends Vehiculo implements ICombustion {
    private double capacidadTanque;
    private double consumoCombustible;

    public Camioneta(int id, String placa, String marca, String modelo, int anio, double costo, double capacidadTanque, double consumoCombustible) {
        super(id, placa, marca, modelo, anio, costo);
        this.capacidadTanque = capacidadTanque;
        this.consumoCombustible = consumoCombustible;
    }

    @Override
    public void recargarCombustible() {
        System.out.println("Cargando combustible de la camioneta a combustión (" + capacidadTanque + "l)");
    }

    @Override
    public int calcularAntiguedad() {
        return Year.now().getValue() - getAnio();
    }

    @Override
    public String toString() {
        return "Camioneta{" + super.toString() + " " +
                "capacidadTanque=" + capacidadTanque +
                ", consumoCombustible=" + consumoCombustible +
                '}';
    }
}
