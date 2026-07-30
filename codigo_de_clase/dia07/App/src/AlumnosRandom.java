import java.util.*;

public class AlumnosRandom {
    public static void main(String[] args) {
        List<String> alumnos = new LinkedList<>(
                List.of(
                        "Javier Sánchez Herrezuelo",
                        "Carmen lucia  Espinosa gallardo",
                        "Pol Bastida González",
                        "Óscar Curros Moure",
                        "Linneth Rodrigues",
                        "Fernando Rossi Gomez Ennes",
                        "José Guilherme Alves Ferreira de Gouveia e Teixeira",
                        "Rafael Charles Costa Ribeiro",
                        "Erika yulieth Beltrán Tovar",
                        "Mayra Abigail Saquilan Romero"
                )
        );

        String respuesta = "";
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int indiceRandom;

        do{
            System.out.println(alumnos);
            // genero numero random
            indiceRandom = rand.nextInt(alumnos.size()); // 0-9
            System.out.println("Alumno: " +  alumnos.get(indiceRandom));

            // quito el alumno que salió
            alumnos.remove(indiceRandom);

            System.out.println("Quieres seguir? (s = Sí)");
            respuesta = input.nextLine();
        }while(respuesta.equalsIgnoreCase("s") && !alumnos.isEmpty());
    }
}
