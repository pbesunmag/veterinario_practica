public class TrabajoImpreion {
    private String usuario;
    private String nombre;
    private String documento;

    public TrabajoImpreion(String usuario, String nombre, String documento) {
        this.usuario = usuario;
        this.nombre = nombre;
        this.documento = documento;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }


    @Override
    public String toString() {
        return "[" + usuario + ", " + nombre + ", " + documento + "]";
    }
}



