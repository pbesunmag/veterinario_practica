import java.util.HashMap;
import java.util.Map;

public class EjMap {
    public static void main(String[] args) {
        Map<String, Integer> personas = new HashMap<>();
        Integer sumaEdades = 0;

        // añado elemento al Map
        personas.put("Ana", 20);
        personas.put("Luca", 40);

        // suma de las edades
        //System.out.println(personas.keySet());
        //System.out.println(personas.get("Ana"));
        for (String nombre : personas.keySet()) {
            //System.out.println( personas.get(nombre));
            sumaEdades += personas.get(nombre);
        }

        System.out.println("Suma edades: " + sumaEdades);

        // Como puedo saber si tengo la llave Ana?
        System.out.println( personas.containsKey("Ana") ? "Ana está" : "Ana no está" );

        boolean presente = false;
        for (String nombre : personas.keySet()) {
           if(nombre.equals("Ana")){
               presente = true;
               // salgo del for cuando encuentro "Ana"
               // para no recorrer todas las keys
               break;
            }
        }
        // presente == true -> presente
        // presente == false -> !presente
        if(presente){
            System.out.println("Ana presente");
        }else{
            System.out.println("Ana no presente");
        }


    }
}
