import java.time.LocalDateTime;

public class MiClaseUtilitaria {

    private MiClaseUtilitaria() {
        //throw  new UnsupportedOperationException("Not supported yet.");
        System.out.println("NO");
    }

    public static int suma(int a, int b) {
        return a+b;
    }

    public static int resta(int a, int b) {
        return a-b;
    }

    // 2026-06-16T10:43:49.403055237 - INFO - Esto es un log de tipo info
    public static void miLog(TipoLog tipoLog, String mensaje){
        System.out.println(LocalDateTime.now() + " - " +  tipoLog.toString() + " - " + mensaje);
    }

    public static double calcularAreaCirculo(int radio){
        return Math.PI * radio * radio;
    }
}
