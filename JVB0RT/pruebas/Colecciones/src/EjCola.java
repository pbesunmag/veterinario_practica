import java.util.LinkedList;
import java.util.Queue;

public class EjCola {
    static void main() {
        Queue<String> cola = new LinkedList<>();
        cola.offer("Pol");
        cola.offer("Nuria");
        cola.offer("Vanessa");

        System.out.println("Siguiente: " + cola.peek());
        System.out.println("Atendido: " + cola.poll());
        System.out.println("Atendido: " + cola.poll());

        System.out.println("Cola actual: " + cola);
    }
}
