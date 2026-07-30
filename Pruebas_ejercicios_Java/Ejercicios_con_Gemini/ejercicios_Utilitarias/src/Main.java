import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int boton;
        Scanner teclado = new Scanner(System.in);

        do {

            System.out.println("---SELECTOR DE TRUCOS---");
            System.out.println();
            System.out.println("1. Cartomagia");
            System.out.println("2. Escapismo");
            System.out.println("3. Mentalismo");
            System.out.println("4. Salir");
            System.out.println("Seleccione una opción");
            boton = teclado.nextInt();

            switch (boton) {
                case 1:
                    System.out.println("Preparando baraja de naipes.");
                    break;
                case 2:
                    if (ValidadorEfectos.EsSeguro("cadenas")){
                        System.out.println("Revisando las cadenas y estructura. Todo en orden.");
                    }else{
                        System.out.println("Alerta! Elemento 'fuego' detectado.");
                    }
                    break;
                case 3:
                    System.out.println("Leyendo la mente al público.");
                    break;
                case 4:
                    System.out.println("Fin de la función");
                    break;
                default:
                    // Añadimos saltos de línea con \n para separarlo bien del menú que viene detrás
                    System.out.println("\n**************************************************");
                    System.out.println("  ¡ALERTA!: No disponemos de esa magia. Elige otra.");
                    System.out.println("**************************************************\n");
                    break;
            }
        } while (boton != 4);
        teclado.close();
    }
}