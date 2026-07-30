import java.util.LinkedList;

public class EjLinkedList {
    public static void main(String[] args) {

        // 1. Creamos la lista enlazada vacía
        LinkedList<TrabajoImpreion> colaImpresion = new LinkedList<>();

        // 2. Añadimos el primer trabajo (el de Pol) usando .add()
        colaImpresion.add(new TrabajoImpreion("T1", "Pol", "informe03.pdf"));

        // 3. Llega el trabajo de Cris y lo ponemos al final de la cola
        colaImpresion.addLast(new TrabajoImpreion("T2", "Cris", "presupuesto.pdf"));

        System.out.println("Trabajos en cola actualmente: " + colaImpresion.size());

        // 4. La impresora procesa el primer elemento y lo saca de la lista
        TrabajoImpreion trabajoAImprimir = colaImpresion.pollFirst();

        if (trabajoAImprimir != null) {
            System.out.println("Imprimiendo ahora mismo: " + trabajoAImprimir.getDocumento() + " de " + trabajoAImprimir.getNombre());
        }

        // 5. Miramos cuántos quedan esperando
        System.out.println("Trabajos que se han quedado esperando: " + colaImpresion.size());

        System.out.println("Nombres de los trabajos en cola:");

        int posicion = 0;
        for (TrabajoImpreion t : colaImpresion) {
            System.out.println(++posicion + ") " + t.getNombre());
        }

        for (int i = 0; i < colaImpresion.size(); i++) {
            System.out.println((i + 1) + ") " + colaImpresion.get(i).getNombre());
        }
    }
}