public class subida_nivel {
    public static void main(String[] args) {
        int nivel = 9;
        System.out.println("Tu nivel actual es " +nivel);
        ++nivel;
        System.out.println ("Entrenas duramente y... Subes al nivel " +nivel);
        if (nivel >= 10) {
            System.out.println("Nivel suficiente para acceder al torneo!");
        } else {
            System.out.println("No tienes suficiente nivel.");
        }
    }
}
