public class Empresa {
    public static void main(String[] args) {
        Desarrollador e1 = new Desarrollador("Davide", 2000, 0);
        e1.setHorasExtra(10);
        Gerente e2 = new Gerente("Ana", 2500, 300);

        System.out.println(e1.getNombre());
        System.out.println(e2.getNombre() + " " +  e2.getSalarioBase() + " " + e2.getBono());

        e1.mostrarInfo(); // Davide 2500
        e2.mostrarInfo(); // Ana 2800

        Empleado[] empleados = {e1, e2};
        for (Empleado empleado : empleados) {
            // System.out.println(empleado.calcularSalario());
            empleado.mostrarInfo();
        }
    }
}
