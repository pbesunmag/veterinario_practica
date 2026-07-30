public class Main {
    public static void main(String[] args) {
        System.out.println("Día 06");
        EmailNotificator email = new EmailNotificator();

        Notificator.info(); // llamada a método static (no necesito el new)

        SmsNotificator sms = new SmsNotificator();
        email.enviar("Hola");
        sms.enviar("Hola");

        Auto v1 = new Auto("Fiat", "AAAA11", "500");

        Pato pato = new Pato();
        pato.nadar();
        pato.volar();
    }
}
