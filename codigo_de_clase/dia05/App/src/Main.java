public class Main {
    public static void main(String[] args) {
        // Istancia del coche1
        Coche coche1 = new Coche();
        coche1.setMarca("Fiat");
        coche1.setModelo("500");
        coche1.setAgno(2025);

        // Istancia del coche2
        Coche coche2 = new Coche("Seat", "Ibiza", 2020);
        coche2.acelerar(50);
        coche2.frenar(20);
        //coche2.mostrarInfo();
        coche2.detener();

        //coche1.mostrarInfo();
        //coche2.mostrarInfo();
        System.out.println(coche2);

        Pokemon pikachu = new Pokemon("Pikachu", "electrico", 1);
        Pokemon charizard = new Pokemon("Charizard", "fuego", 3);

        System.out.println(pikachu);
        System.out.println(charizard);

        for (int i = 1; i <= 10; i++) {
            pikachu.atacar();
        }

        System.out.println(pikachu);

    }
}
