import javax.sound.midi.SoundbankResource;
import java.util.HashSet;

public class EjSet {
    static void main() {
        HashSet<String> paises = new HashSet<>();

        paises.add("España");
        paises.add("Francia");
        paises.add("Alemania");

        System.out.println("Paises:");
        System.out.println(paises);

    }
}
