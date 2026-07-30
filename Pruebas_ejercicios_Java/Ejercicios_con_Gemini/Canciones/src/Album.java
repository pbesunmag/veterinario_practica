import java.util.ArrayList;

public class Album {

    private String nombreAlmbum;

    ArrayList<Cancion> canciones = new ArrayList<>();

    public void añadirCancion(Cancion c){
        canciones.add(c);
    }

    public Album(String nombreAlmbum){
        this.nombreAlmbum = nombreAlmbum;
        this.canciones = new ArrayList<>();
    }

    public void mostrarDuracionTotal() {
        int totalSegundos = 0;

        for (Cancion c : canciones) {
            totalSegundos += c.getduracionSegundos();

        }

        int minutos = totalSegundos / 60;
        int segundosRestantes = totalSegundos % 60;
        System.out.println("La duración del álbum es de " + minutos + " minutos y " + segundosRestantes + " segundos.");
    }
}
