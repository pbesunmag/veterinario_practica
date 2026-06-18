public class Cancion {
    private String titulo;
    private int duracionSegundos;

    public Cancion(String titulo, int duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getduracionSegundos() {
        return duracionSegundos;
    }
}
