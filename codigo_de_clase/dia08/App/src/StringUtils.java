public class StringUtils {
   public static boolean isNullOrEmpty(String cadena){
       return cadena == null || cadena.isEmpty();
   }

   public static int stringLength(String cadena){
       // "" -> 0
       // "      " -> 0
       // "Stefano" -> 7
       // "  Stefano    " -> 7 (trim = elimina los espacios antes o despues)
       cadena = cadena.trim();
       if(cadena.isBlank()){
           return 0;
       }
       return cadena.length();


   }
}
