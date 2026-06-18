import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Estudiantes {
    static void main() {
        List<String> alumnos = new LinkedList<>(
                List.of(
                        "Pol",
                        "Rafa",
                        "Linneth",
                        "Oscar",
                        "Javier",
                        "Mayra"
                )
        );

        String respuesta = "";
        Random rand = new Random();
        Scanner input = new Scanner(System.in);
        int indiceRandom;

        do {
            System.out.println(alumnos);
            indiceRandom = rand.nextInt(alumnos.size());
            System.out.println("Alumno: " + alumnos.get(indiceRandom));

            alumnos.remove(indiceRandom);

            System.out.println("¿Quieres continuar? (S = Sí, N = No)");
            input.nextLine();
            respuesta = input.nextLine();
        } while (respuesta.equalsIgnoreCase("s") && !alumnos.isEmpty());
    }
}
