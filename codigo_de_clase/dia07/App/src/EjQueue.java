import java.util.LinkedList;
import java.util.Queue;

public class EjQueue {
    public static void main(String[] args) {
        // FIFO (First In, First Out): el primero a entrar es el primero en salir
        Queue<String> turno = new LinkedList<>();

        // llegan los pacientes
        turno.offer("Tomás");
        turno.offer("Elena");
        turno.offer("Vanesa");

        // siguiente sin quitar
        System.out.println("Siguiente: " + turno.peek());
        System.out.println("Atendido: " + turno.poll());
        System.out.println("Atendido: " + turno.poll());

        System.out.println("Cola restante: " + turno);

    }
}
