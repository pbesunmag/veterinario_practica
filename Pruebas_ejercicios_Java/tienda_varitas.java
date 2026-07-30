public class tienda_varitas {

    public static void main (String [] args)
    {
int monedas = 50;
int varita_precio=20;


System.out.println("Bienvenido a la tienda de varitas magicas.Una varita cuesta "+varita_precio+" monedas. Tienes "+monedas+" monedas.");
monedas=monedas-varita_precio;
System.out.println("Aquí tiene su varita. Ahora te quedan"+monedas+" monedas.");
    }
}