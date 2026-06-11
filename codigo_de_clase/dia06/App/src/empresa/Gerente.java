package empresa;

public class Gerente extends Empleado {
    private int bono;

    public Gerente(String nombre, double salarioBase, int bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    public int getBono() {
        return bono;
    }

    public void setBono(int bono) {
        this.bono = bono;
    }

    // implementación concreta del método de la interfaz Pagable
    @Override
    public double calcularSalario() {
        return getSalarioBase()+bono;
    }


    // implementación concreta del método de la interfaz Reportable
    @Override
    public String generarReporte() {
        return "Gerente: " + getNombre() + " - " + getSalarioBase() + " - " + getBono();
    }
}
