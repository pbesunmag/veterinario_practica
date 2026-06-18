import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int boton;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.println("---REPRODUCTOR DE MUSICA---");
            System.out.println("1. Reproducir canción");
            System.out.println("2. Play/Pausar");
            System.out.println("3. Comprobar canción");
            System.out.println("4. Volumen");
            System.out.println("5. Cerrar");
            System.out.println();
            boton = teclado.nextInt();

            switch (boton) {
                case 1:
                    System.out.println("Reproduciendo canción");
                    System.out.println();
                    break;

                case 2:
                    System.out.println("Pausando canción");
                    System.out.println();
                    break;

                case 3:
                    String formato;
                    do {
                        System.out.println("Indique formato de canción");
                        formato = teclado.next();
                        ValidadorCancion.FormatValido(formato);
                    } while (!formato.equals("mp3") && !formato.equals("wav"));
                    break;

                case 4:
                    int opcion;
                    System.out.println("Qué quieres hacer?");
                    System.out.println("1. Subir volumen");
                    System.out.println("2. Bajar volumen");
                    System.out.println("3. Subir volumen al máximo");
                    System.out.println("4. Bajar volumen al mínimo");
                    System.out.println("5. Nada");
                    System.out.println();

                    opcion = teclado.nextInt();
                    switch (opcion) {
                        case 1:
                            ControlVolumen.SubirVolumen();
                            break;
                        case 2:
                            ControlVolumen.BajarVolumen();
                            break;
                        case 3:
                            ControlVolumen.VolumenMax();
                            break;
                        case 4:
                            ControlVolumen.Silenciar();
                            break;
                        case 5:
                            break;
                        default:
                            System.out.println("Opción no válida");
                            break;
                    }
                    break;
                case 5:
                    System.out.println("Cerrando reproductor");
                    System.out.println();
                    break;

                default:
                    System.out.println("Opción no válida");
                    System.out.println();
                    break;
            }
        }
        while (boton != 5);
        teclado.close();
    }
}


