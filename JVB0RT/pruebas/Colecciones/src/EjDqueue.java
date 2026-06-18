import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class EjDqueue {
    static void main() {
        Deque<String> historial = new ArrayDeque<String>();


        historial.addFirst("google.com");
        historial.addFirst("github.com");
        historial.addFirst("stackoverflow.com");

        System.out.println(historial);

        System.out.println("Atràs: " + historial.pollFirst());

        historial.addFirst("stackoverflow.com");

        System.out.println(historial);

    }
}
