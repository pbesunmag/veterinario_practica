public class Condicionales {
    public static void main(String[] args) {
        float temperatura = 18;

        System.out.println("Inicio");

        /*************** If-Else ***************/

        // quiero imprimir "Encender aire acondicionado" solo si la temperatura es >= 28
        if (temperatura >= 28) {
            System.out.println("Encender aire acondicionado");
        } else {
            System.out.println("No hace falta el aire non acondicionado");
        }

        // nota >= 9 excelente
        // nota entre 5 y 8 aprobado
        // nota <5 no aprobado
        int nota = 10;

        /*************** If's concadenados y anidados ***************/
        if (nota >= 9) {
            System.out.println("Excelente");
        } else if (nota >= 5) {
            // aqui entro si la nota está entre 5 y 8 incluidos
            if (nota >= 7) {
                System.out.println("Aprobado bien");
            } else {
                System.out.println("Aprobado regular");
            }
        } else {
            System.out.println("No aprobado");
        }

        /*************** Switch ***************/
        int dia = 1;

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jeves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Día no valido");
        }

        switch (nota) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("No aprobado");
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                System.out.println("Aprobado");
                break;
            case 9:
            case 10:
                System.out.println("Excelente");
                break;
            default:
                System.out.println("Nota no valida");
        }

        System.out.println("Fin");
    }
}
