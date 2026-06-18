public class pruebaCoches {
    static void main() {
        Transporte coche1 = new Transporte();
        Transporte coche2 = new Transporte();


        coche1.datos("5548-FYW", "Cytroen Picasso", 100);
        coche2.datos("1234-AAA", "Mazda 3", 5);

        do {
            coche1.arrancar();
            coche2.arrancar();
            break;
        } while (coche1.combustible > 0 || coche2.combustible > 0);
    }
}
