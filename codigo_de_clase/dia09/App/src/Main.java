import java.util.Random;

public class Main {
    public static void main(String[] args) {

        System.out.println("Start");

        // Excepción verificada - ClassNotFoundException
        try {
            System.out.println("1");
            Class<?> clase = Class.forName("java.lang.Stringggg");
            //Class<?> clase = Class.forName("Hola");
            System.out.println("Clase encontrada: " + clase.getName());
            System.out.println("Es una clase del paquete: " + clase.getPackageName());
            System.out.println("2");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }finally {
            System.out.println("Esto siempre se ejecuta!");
        }

        // Excepción no verificada - NullPointerException
        try {
            String text = null;
            text.length();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        try {
            excepcionRandom();
        } catch (MyException e) {
            System.out.println("Error personalizado");
            System.out.println("ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error generico");
            System.out.println("ERROR: " + e.getMessage());
        }

        try{
            try{
                excepcionRandom();
            }catch(Exception e){
                System.out.println("Va en error pero quiero agregar libro");
            }
            agregarLibro("", "Bill Gates", 2022);
            //agregarLibro("Código fuente", "Bill Gates", 2022);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        System.out.println("End");

    }

    private static void agregarLibro(String titulo, String autor, int agno) {
        if (titulo == null || titulo.isBlank() || autor == null || autor.isBlank() || agno <= 0) {
            throw new DatosInvalidosException("Datos invalidos");
        }
        System.out.println("Libro agregado");
    }

    private static void excepcionRandom() throws MyException {
        Random random = new Random();
        if (random.nextInt(2) == 0) {
            throw new RuntimeException("Salió 0, RuntimeException");
        } else {
            throw new MyException("Salió 1, myException ");
        }
    }
}
