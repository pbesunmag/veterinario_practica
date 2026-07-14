import java.time.Year;

public class Auto extends Vehiculo implements IElectrico{
    private long capacidadBateria;
    private int autonomia;

    public Auto(int id, String placa, String marca, String modelo, int anio, double costo, long capacidadBateria, int autonomia) {
        super(id, placa, marca, modelo, anio, costo);
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    @Override
    public void cargarEnergia() {
        System.out.println("Cargando energía del coche eléctrico (" + capacidadBateria + "mAh)");
    }

    @Override
    public int calcularAntiguedad() {
        return Year.now().getValue() - getAnio();
    }

    @Override
    public String toString() {
        return "Auto{" + super.toString() + " " +
                "capacidadBateria=" + capacidadBateria +
                ", autonomia=" + autonomia +
                '}';
    }
}
