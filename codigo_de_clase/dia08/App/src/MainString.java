import java.util.Scanner;

public class MainString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opt;
        String cadena;

        while (true) {
            visualizoMenu();
            opt = sc.nextInt();
            sc.nextLine(); // Limpio lo Scanner
            switch (opt) {
                case 0:
                    System.out.println("Adios!");
                    sc.close();
                    return;
                case 1:
                    System.out.println("Introducir una cadena de texto:");
                    cadena = sc.nextLine();
                    // Esta funcion tiene que decirme su la cadena que le paso es null o vacia
                    System.out.println(StringUtils.isNullOrEmpty(cadena));
                    break;
                case 2:
                    System.out.println("Introducir una cadena de texto:");
                    cadena = sc.nextLine();
                    System.out.println(StringUtils.stringLength(cadena));
                    break;
                case 3:
                    System.out.println("Introducir una cadena de texto:");
                    cadena = sc.nextLine();
                    System.out.println(StringUtils.consonantCount(cadena));
                    break;
                default:
                    System.out.println("Operación no valida!");
            }
        }
    }

    // return the number of consonants the string contains
    // Input: "Hello World" Output: 7
    // Input: "Alphabets" Output: 6

    private static void visualizoMenu() {
        System.out.println("\nMenu:");
        System.out.println("0 - Salir");
        System.out.println("1 - isNullOrEmpty");
        System.out.println("2 - stringLength");
        System.out.println("3 - consonantCount");
    }
}
