public class Main {
    public static void main(String[] args) {
        // creo un instancia de Coche o sea creo el objeto c1
        Coche c1 = new Coche("Fiat", "500");
        Coche c2 = new Coche("Ferrari", "F50");

        // Como puedo imprimir la marca del c1?
        System.out.println(c1.getMarca());

        // Como puedo imprimir el modelo del c2?
        System.out.println(c2.getModelo());

        Coche c3 = new Coche();
        c3.setMarca("Seat");
        c3.setModelo("Ibiza");
        System.out.println(c3.getMarca() + " " + c3.getModelo() + " velocidad " + c3.getVelocidadActual());
        c3.setVelocidadActual(-100);
        System.out.println(c3.getMarca() + " " + c3.getModelo() + " velocidad " + c3.getVelocidadActual());

    }
}
