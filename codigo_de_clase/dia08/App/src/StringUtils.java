public class StringUtils {
    public static boolean isNullOrEmpty(String cadena) {
        return cadena == null || cadena.isEmpty();
    }

    public static int stringLength(String cadena) {
        // "" -> 0
        // "      " -> 0
        // "Stefano" -> 7
        // "  Stefano    " -> 7 (trim = elimina los espacios antes o despues)
        cadena = cadena.trim();
        if (cadena.isBlank()) {
            return 0;
        }
        return cadena.length();
    }

    public static int consonantCount(String cadena) {
        int contadorConsonantes = 0;

        if (!cadena.isEmpty()) {
            String cadenaMinuscula = cadena.toLowerCase();
            // convierto la cadena de texto en un vector
            char[] letras = cadenaMinuscula.toCharArray();
            for (char letra : letras) {
                boolean esLetra = (letra >= 'a' && letra <= 'z');
                boolean vocal = (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u');
                if (esLetra && !vocal) {
                    contadorConsonantes++;
                }
            }
        }
        return contadorConsonantes;
    }
}
