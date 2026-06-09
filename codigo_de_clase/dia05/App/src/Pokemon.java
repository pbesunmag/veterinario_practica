public class Pokemon {
    private String nombre;
    private String tipo;
    private int nivel;
    private int experiencia;

    public Pokemon(String nombre, String tipo, int nivel) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.experiencia = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNivel() {
        return nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    private void subirDeNivel(){
        this.nivel++;
        System.out.println("El Pókemon " + this.nombre + " subió al nivel " + this.nivel);
    }

    public void atacar(){
        System.out.println("El Pókemon " + this.nombre + " está utilizando un ataque de tipo " + this.tipo);
        this.experiencia += 20;
        if(this.experiencia >= 100){
            subirDeNivel();
            // Reseteo la experiencia
            this.experiencia = 0;
        }
        System.out.println("Experiencia actual: " + this.experiencia);
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", nivel=" + nivel +
                ", experiencia=" + experiencia +
                '}';
    }
}
