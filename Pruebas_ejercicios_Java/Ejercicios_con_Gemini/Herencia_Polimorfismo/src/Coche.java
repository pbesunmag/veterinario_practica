public class Coche extends Vehículo {

    public Coche(String marca){
        super(marca);
    }

    @Override
    public void conducir() {
        System.out.println("Coche circulando por la carretera.");
    }

}
