import java.util.HashSet;

public class EjSet {
    public static void main(String[] args) {
        HashSet<String> paises = new HashSet<>();

        paises.add("Brasil");
        paises.add("Argentina");
        paises.add("España");
        paises.add("España"); // se ignora

        System.out.println("Paises:");
        System.out.println(paises);
    }
}
