public class Datosinvalidos extends RuntimeException {
    public Datosinvalidos(String message) {
        super("ERROR --" + message);
    }
}

