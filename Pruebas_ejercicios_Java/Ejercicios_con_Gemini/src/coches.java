import java.util.*;

public class coches {
    static void main() {
        Map<String, String> coches = new HashMap<>();
        Scanner teclado = new Scanner(System.in);

        coches.put("1234-BBB", "Mazada CX-30");
        coches.put("5548-FYW", "Cytroen Piccasso");

        System.out.println("Introduce matrícula para buscar: ");
        String matricula = teclado.nextLine();

        if (coches.containsKey(matricula)) {
            System.out.println("El coche con matricula " + matricula + " es un " + coches.get(matricula));
        }

        Queue<String> colaTaller = new LinkedList<>();

        colaTaller.add(coches.get("1234-BBB"));
        colaTaller.add(coches.get("5548-FYW"));

        System.out.println("El mecánico atendera al siguiente coche ");
        System.out.println("Atendiendo a: " + colaTaller.poll());

        List<String> listaPiezas = new LinkedList<>();

        listaPiezas.add("Carburador");
        listaPiezas.add("Bujía");
        listaPiezas.add("Colector");

        System.out.println("Lista de piezas para la reparación: ");

        for (String pieza : listaPiezas) {
            System.out.println("- " + pieza);
        }
        System.out.println("El mecánico atendera al siguiente coche ");
        System.out.println("Atendiendo a: " + colaTaller.poll());

        teclado.close();
    }

}
