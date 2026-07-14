import java.util.LinkedList;
import java.util.List;

public class EjLinkedList {
    public static void main(String[] args) {
        LinkedList<TrabajoImpresion> ll = new LinkedList<>(
                List.of(
                        new TrabajoImpresion("T1", "Stefano", "Informe03.pdf"),
                        new TrabajoImpresion("T2", "Ana", "Informe02.pdf"),
                        new TrabajoImpresion("T3", "Luca", "CV.pdf")
                )
        );

        // Añado un elemento al principio
        ll.addFirst(new TrabajoImpresion("T4", "Javier", "Informe01.pdf"));

        // Añado un elemento al final
        ll.addLast(new TrabajoImpresion("T5", "Pol", "Presentacion.pdf"));

        // imprimo el trabajo en la posición 2
        System.out.println("Trabajo en la posición 2: " + ll.get(2));

        // Elimino el elemento en la posición 2
        ll.remove(2);

        System.out.println("Trabajos:");
        for (TrabajoImpresion t : ll) {
            System.out.println(t);
        }

        System.out.println("Nombres:");
        // 1) Javier
        int pos = 0;
        for (TrabajoImpresion t : ll) {
            System.out.println(++pos + ") " + t.getNombre());
        }

        System.out.println("Nombres:");
        for (int i = 0; i < ll.size(); i++) {
            System.out.println((i + 1) + ") " + ll.get(i).getNombre());
        }


    }
}
