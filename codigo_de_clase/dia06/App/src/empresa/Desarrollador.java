package empresa;

public class Desarrollador extends Empleado{
    private int horasExtra;

    public Desarrollador(String nombre, double salarioBase, int horasExtra) {
        super(nombre, salarioBase);
        this.horasExtra = horasExtra;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }

    // implementación concreta del método de la interfaz Pagable
    @Override
    public double calcularSalario() {
        return getSalarioBase() + (horasExtra * 50);
    }

    // implementación concreta del método de la interfaz Reportable
    @Override
    public String generarReporte() {
        return "Desarrollador: " + getNombre() + " - " + getSalarioBase() + " - " + getHorasExtra();
    }
}
