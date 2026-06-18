import java.util.Random;

public class Main {
    static void main(String[] args) {

        System.out.println("Start");

        try {
            System.out.println("1");
            Class<?> clase = Class.forName("java.lang.String");
            System.out.println("Clase encontrada " + clase.getName());
            System.out.println("Es una clase del paquete " + clase.getPackageName());
            System.out.println("2");
        } catch (Exception e) {
            System.out.println("ERROR " + e.getMessage());
        }finally {
            System.out.println("Esto siempre se ejecuta");
        }

        try {
            String text = null;
            text.length();
        } catch (Exception e) {
            System.out.println("ERROR " + e.getMessage());
        }
        try {
            excepcionRandom();
        } catch (myException e) {
            System.out.println("ERROR PERSONALIZADO");
            System.out.println("ERROR " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error generico");
            System.out.println("ERROR " + e.getMessage());
        } finally {
            System.out.println("Siempre ejecutamos esto");
        }

        try {
            try {
                excepcionRandom();
            } catch (Exception e) {
                System.out.println("Da error, pero agrega el libro");
            }

            agregarLibro("El señor de los anillos", "R.R.Tolkien", 1822);
        }catch (Exception e){
            System.out.println("ERROR " + e.getMessage());
        }
        System.out.println("End");

    }

    private static void agregarLibro(String titulo, String autor, int año) {
        if (titulo == null || titulo.length() == 0 || titulo.isEmpty() || titulo.isBlank() || autor == null || autor.length() == 0 || autor.isEmpty() || autor.isBlank() || año <= 0)
        throw new Datosinvalidos("Los datos son incorrectos");
            System.out.println("Agregando libro");
    }

    private static void excepcionRandom() throws myException {
        Random random = new Random();
        if (random.nextInt(2) == 0) {
            throw new RuntimeException("Salió 0, RuntimeException");
        } else {
            throw new myException("Salió 1, myException");
        }
    }
}