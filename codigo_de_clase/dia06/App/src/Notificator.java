public interface Notificator {
    void enviar(String mensaje);

    static void info() {
        System.out.println("Información sobre notificator");
    }

}
