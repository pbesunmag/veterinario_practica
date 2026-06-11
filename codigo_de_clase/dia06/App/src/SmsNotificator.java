public class SmsNotificator implements Notificator {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando sms: " + mensaje);
    }
}
