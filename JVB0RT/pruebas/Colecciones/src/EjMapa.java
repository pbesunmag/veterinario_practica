import java.util.HashMap;
import java.util.Map;

public class EjMapa {
    static void main() {
        Map<String, Integer> personas = new HashMap<>();
        Integer suma = 0;

        personas.put("Pol", 30);
        personas.put("Nuria", 25);

        System.out.println(personas.keySet());
        for (String nombre : personas.keySet()) {
            suma += personas.get(nombre);
        }
        System.out.println("Suma de las edades: " + suma);

        System.out.println(personas.containsKey("Pol") ? "Pol está" : "Pol no está");

        boolean presente = false;
        for (String nombre : personas.keySet()) {
            if (nombre.equals("Pol")) {
                presente = true;
                break;
            }

        }
        if(presente){
            System.out.println("Pol presente");
        }else{
            System.out.println("Pol no presente");
        }
    }
}