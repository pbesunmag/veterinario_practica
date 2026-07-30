public class PuertaMadera implements Bloqueable{


    @Override
    public void bloquear() {
        System.out.println("Cerrando puerta");
    }

    @Override
    public void desbloquear() {
        System.out.println("Abriendo puerta");

    }
}
