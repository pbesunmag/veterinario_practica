import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EjArarayList {
    static void main() {
        List<Integer> notas = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        String respuesta = "";
        Integer sumaNotas = 0;

        System.out.println("Bienvenidos a la aplicación para calcular tu media!");

        do{
            System.out.println("Introduce tu nota: ");
            notas.add(teclado.nextInt());
            System.out.println("¿Quieres continuar? (S = Sí, N = No)");

            teclado.nextLine();

            respuesta = teclado.nextLine();
        }while(respuesta.equalsIgnoreCase("S"));

        System.out.println(notas.toString());

        for(Integer nota: notas){
            sumaNotas += nota;
        }
        System.out.println("La media de las notas es " + (double) sumaNotas/notas.size());

        System.out.println(notas.get(0));
        System.out.println(notas.getFirst());


        System.out.println(notas.get(notas.size()-1));
        System.out.println(notas.getLast());

    }
}
