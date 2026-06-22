/* #################
 * ## PALINDROMOS ##
 * #################
 *
 *  Crea una función palindromo que acepta como parametro una cadena de texto (sin acentos) y que devuelva el
 *  valor booleano true si la cadena de texto corresponde a un palindromo (false si no).
 *  Ejemplos palindromos:
 *       "Anita lava la tina"
 *       "Somos o no somos"
 *       "Ana"
 *
 */


public class EjPalindromo {
    public static void main(String[] args) {
        System.out.println(esPalindromo("Stefano")); // false
        System.out.println(esPalindromo(null)); // false
        System.out.println(esPalindromo("")); // false
        System.out.println(esPalindromo("     ")); // false
        System.out.println(esPalindromo("Anita lava la tina")); // true
        System.out.println(esPalindromo("Somos o no somos")); // true
        System.out.println(esPalindromo("Ana")); // true

    }

    private static boolean esPalindromo(String str) {
        if (str == null || str.isBlank()) {
            return false;
        }

        // transformo en minuscula, elimino los espacios y guardo en una nueva variable
        String strFormateada = str.toLowerCase().replace(" ", "");

        // guardo en otra variable de tipo String la cadena de texto transformada dandole la vuelta
        String strFormateadaAlReves = "";
        for (int i = strFormateada.length() -1 ; i >= 0 ; i--) {
            //System.out.print(strFormateada.charAt(i));
            char c = strFormateada.charAt(i);
            strFormateadaAlReves += c;
        }

        //System.out.println(strFormateada);
        //System.out.println(strFormateadaAlReves);

        // comparo las dos nuevas variable
        // return true si son iguales
        // return false si distintas
        return strFormateadaAlReves.equals(strFormateada);
    }
}
