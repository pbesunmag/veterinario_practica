import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EjArrayListV2 {
    public static void main(String[] args) {
        List<Integer> notas = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        String respuesta = "";
        Integer sumaNotas = 0;
        Integer notaIn;

        System.out.println("Bienvenidos a la aplicación para calcular la media!");

        do{
            System.out.println("Introduce la nota: ");
            notaIn = input.nextInt();
            notas.add(notaIn);
            sumaNotas += notaIn;
            System.out.println("Quieres seguir? (s = Sí)");

            // limpio lo scanner
            input.nextLine();

            respuesta = input.nextLine();
        }while(respuesta.equalsIgnoreCase("s"));

        System.out.println(notas.toString());

        System.out.println("La media de las notas es: " + (double) sumaNotas / notas.size() );

        // Primer elemento: 0
        System.out.println(notas.get(0));
        System.out.println(notas.getFirst());
        

        // Ultimo elemento
        System.out.println(notas.get(notas.size()-1));
        System.out.println(notas.getLast());


    }
}
