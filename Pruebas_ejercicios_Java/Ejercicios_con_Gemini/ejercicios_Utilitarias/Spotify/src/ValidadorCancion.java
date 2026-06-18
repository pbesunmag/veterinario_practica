public class ValidadorCancion {
    private ValidadorCancion() {
    }

    public static boolean FormatValido(String formato) {
        if (formato.equals("mp3") || formato.equals("wav")) {
            System.out.println("Formato válido");
            return true;
        } else {
            System.out.println("Formato no válido");
            return false;
        }
    }
}
