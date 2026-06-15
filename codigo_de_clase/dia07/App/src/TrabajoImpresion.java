public class TrabajoImpresion {
    private String id;
    private String nombre;
    private String documento;

    public TrabajoImpresion(String id, String nombre, String documento) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " -> " + documento;
    }
}
