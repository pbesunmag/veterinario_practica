import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehiculo> flota = new ArrayList<>();

        flota.add(new Auto(1, "ASD123", "Tesla", "Model Y", 2021, 45000.00, 750000, 12));
        flota.add(new Moto(2, "AAAA", "Ducati", "Multistrada", 2023, 16000, 900, "V2", 18));
        flota.add(new Camioneta(3, "WWWWW", "Ford", "Transit", 2010, 10000, 80, 12));

        System.out.println("Inventario vehiculos:");
        for (Vehiculo v : flota) {
            System.out.println(v);
            System.out.println("Antiguedad: " + v.calcularAntiguedad() + " años");

            /*
            if (v instanceof IElectrico e) {
                e.cargarEnergia();
            } else if (v instanceof ICombustion c) {
                c.recargarCombustible();
            }
            */

            if (v instanceof IElectrico) {
                ((IElectrico) v).cargarEnergia();
            } else {
                ((ICombustion) v).recargarCombustible();
            }

            System.out.println();
        }
    }
}
