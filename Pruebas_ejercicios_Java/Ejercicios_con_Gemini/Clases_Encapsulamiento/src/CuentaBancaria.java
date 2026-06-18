public class CuentaBancaria {

    private String titular;
    private double saldo;


    public CuentaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0.0;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
            System.out.println("Se ha ingresado " + cantidad + " €.");
            System.out.println("Saldo actual " + saldo + " €");
        } else {
            System.out.println("La cantidad ingresada no es válida.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            this.saldo -= cantidad;
            System.out.println("Se ha retirado " + cantidad + " €.");
            System.out.println("Saldo actual " + saldo + " €");
        } else {
            System.out.println("La cantidad retirada no es válida. Saldo insuficiente.");
        }
    }
}