public class DatosInvalidosException extends RuntimeException {
    public DatosInvalidosException(String message) {
        super("ERROR -- " + message);
    }
}
