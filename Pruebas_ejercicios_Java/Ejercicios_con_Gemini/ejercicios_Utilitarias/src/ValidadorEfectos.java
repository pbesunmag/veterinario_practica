public class ValidadorEfectos {
    private ValidadorEfectos() {
    }

    public static boolean EsSeguro(String elemento){
        if (elemento.equals("fuego")){
            System.out.println("No es seguro.");
            return false;

        }else{
            System.out.println("Es seguro.");
            return true;
        }
    }
}
