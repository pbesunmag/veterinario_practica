public class Condicionales {
    public static void main(String[] args) {
        float temperatura = 18;

        System.out.println("Inicio");

        // quiero imprimir "Encender aire acondicionado" solo si la temperatura es >= 28
        if(temperatura >= 28){
            System.out.println("Encender aire acondicionado");
        }else{
            System.out.println("No hace falta el aire non acondicionado");
        }

        // nota >= 9 excelente
        // nota entre 5 y 8 aprobado
        // nota <5 no aprobado
        int nota = 6;

        /*************** If's concadenados y anidados ***************/
        if(nota >= 9){
            System.out.println("Excelente");
        } else if (nota >= 5) {
            // aqui entro si la nota está entre 5 y 8 incluidos
            if(nota >= 7){
                System.out.println("Aprobado bien");
            }else{
                System.out.println("Aprobado regular");
            }

        } else {
            System.out.println("No aprobado");
        }


        System.out.println("Fin");


    }
}
