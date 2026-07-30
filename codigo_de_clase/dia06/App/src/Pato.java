public class Pato extends Animal implements Nadador, Volador {
    @Override
    public void nadar() {
        System.out.println("Estoy nadando!");
    }

    @Override
    public void volar() {
        System.out.println("Estoy volando!");

    }
}
