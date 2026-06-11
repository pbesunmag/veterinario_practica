public class Coche {
    // Atributos
    private String marca;
    private String modelo;
    private int velocidadActual;

    // Constructor
    public Coche() {
        this.velocidadActual = 0;
    }

    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadActual = 0;
    }

    // SETTERS
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getVelocidadActual() {
        return velocidadActual;
    }

    // SETTERS
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setVelocidadActual(int velocidadActual) {
        if(velocidadActual > 0){
            this.velocidadActual = velocidadActual;
        }

    }
}
