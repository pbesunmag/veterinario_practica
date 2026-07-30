/*
    Have the function NumberReverse(str) take the str parameter being passed which will be a string of numbers,
    and return a new string with the numbers in reverse order.
    Examples
        Input: "1 2 3"
        Output: "3 2 1"
        Input: "10 20 50"
        Output: "50 20 10"
*/
public class NumberReverseExercise {
    public static void main(String[] args) {
        System.out.println("->"+ NumberReverse("1 2 3") + "<-");
        System.out.println("->"+ NumberReverse("10 20 50") + "<-");
        /*
        String email = "stefano.peraldini@gmail.com";
        System.out.println(email);
        String[] partesEmail = email.split("@");
        System.out.println(partesEmail[0]);
        System.out.println(partesEmail[1]);
        String nombres = "Stefano,Alba,Noemi,Leo";
        String[] nombresVector = nombres.split(",");
        int posUltimoElemento = nombresVector.length-1;
        System.out.println(nombresVector[posUltimoElemento]);
        */
    }

    private static String NumberReverse(String str) {
        String resultado = "";

        String[] numeros =  str.split(" ");

        for (int i = numeros.length - 1; i >= 0 ; i--) {
            //System.out.println(numeros[i]);
            resultado += numeros[i] + " ";
        }
        return resultado.trim();
    }
}
