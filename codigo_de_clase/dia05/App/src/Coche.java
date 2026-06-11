public class Coche {
    private String marca;
    private String modelo;
    private int agno;
    private double velocidad;

    public Coche() {
        this.velocidad = 0;
    }

    public Coche(String marca, String modelo, int agno) {
        this.marca = marca;
        this.modelo = modelo;
        this.agno = agno;
        this.velocidad = 0;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAgno() {
        return agno;
    }

    public void setAgno(int agno) {
        this.agno = agno;
    }

    public void mostrarInfo(){
        System.out.println(marca + " " +  modelo + " " + agno + " " + velocidad);
    }

    public void acelerar(double incremento) {
        if(incremento > 0){
            this.velocidad += incremento;
            System.out.println("La nueva velocidad es: " + this.velocidad);
        }
    }

    public void frenar(double decremento) {
        if(decremento > 0){
            this.velocidad -= decremento;
            if(this.velocidad < 0){
                this.velocidad = 0;
            }
            System.out.println("La nueva velocidad es: " + this.velocidad);
        }
    }

    public void detener(){
        this.velocidad = 0;
    }

    @Override
    public String toString() {
        return  "marca='" + marca + "'" +
                ", modelo='" + modelo + "'" +
                ", año=" + agno +
                ", velocidad=" + velocidad;
    }
}
