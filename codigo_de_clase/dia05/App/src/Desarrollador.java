public class Desarrollador extends Empleado {
    private int horasExtra;

    public Desarrollador(String nombre, int salario, int horasExtra) {
        super(nombre, salario); // llamo el constructor de Empleado
        this.horasExtra = horasExtra;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }

    @Override
    public double calcularSalario() {
        return this.getSalarioBase() + (horasExtra * 50);
    }
}
