import java.util.ArrayDeque;
import java.util.Deque;

public class EjDeque {
    public static void main(String[] args) {
        // FIFO o LIFO
        Deque<String> historial = new ArrayDeque<String>();

        // Simulo la navegación en páginas web, añadiendo siempre al principio
        historial.addFirst("google.com");
        historial.addFirst("github.com");
        historial.addFirst("stackoverflow.com");

        // imprimo el historial
        System.out.println("Historial: " + historial);

        // Navego atrás
        System.out.println("Atrás: " + historial.pollFirst());

        // Vuelvo delante
        historial.addFirst("stackoverflow.com");

        // Eliminar el más antiguo
        historial.pollLast();

        // imprimo el historial
        System.out.println("Historial: " + historial);





    }
}
