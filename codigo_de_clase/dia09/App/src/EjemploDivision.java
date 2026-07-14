public class EjemploDivision {
    public static void main(String[] args) {
        int res;
        try{
            res = division(4,0);
            System.out.println(res);
        }catch(ArithmeticException e){
            System.out.println("ERROR -- " + e.getMessage());
        }

        System.out.println("Fin");

    }

    private static int division(int divisor, int dividendo) {
        if(dividendo == 0) {
            throw new ArithmeticException("El dividendo no puede ser 0");
        }
        return divisor / dividendo;
    }
}
