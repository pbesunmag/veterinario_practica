import java.time.Year;

public class Moto extends Vehiculo implements ICombustion{
    private int cilindrada;
    private String tipoMotor;
    private int capacidadTanque;

    public Moto(int id, String placa, String marca, String modelo, int anio, double costo, int cilindrada, String tipoMotor, int capacidadTanque) {
        super(id, placa, marca, modelo, anio, costo);
        this.cilindrada = cilindrada;
        this.tipoMotor = tipoMotor;
        this.capacidadTanque = capacidadTanque;
    }


    @Override
    public void recargarCombustible() {
        System.out.println("Cargando combustible de la moto a combustión (" + capacidadTanque + "l)");
    }

    @Override
    public int calcularAntiguedad() {
        return Year.now().getValue() - getAnio();
    }

    @Override
    public String toString() {
        return "Moto{" + super.toString() + " " +
                "cilindrada=" + cilindrada +
                ", tipoMotor='" + tipoMotor + '\'' +
                ", capacidadTanque=" + capacidadTanque +
                '}';
    }
}
