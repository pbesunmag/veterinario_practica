public class Auto extends Vehiculo{
    private String matricula;
    private String modelo;

    public Auto(String marca, String matricula, String modelo) {
        super(marca);
        this.matricula = matricula;
        this.modelo = modelo;
    }

    @Override
    public void arrancar() {
        System.out.println("La auto " + modelo + " esta arrancando");
    }

    @Override
    public void detener() {
        System.out.println("La auto " + modelo + " se está detenendo");
    }
}
