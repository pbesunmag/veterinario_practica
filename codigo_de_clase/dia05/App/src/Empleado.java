public class Empleado {
    // encapsulamiento
    private String nombre;
    private double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    // Este método lo vamos a sobrescribir
    // TODO
    // FIXME
    public double calcularSalario() {
        return this.salarioBase;
    }

    public void mostrarInfo() {
        System.out.println("Empleado: " + this.nombre + " Salario: " + calcularSalario());
    }
}
