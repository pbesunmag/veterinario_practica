public class CajaFuerte implements Bloqueable{

    int pwd = 2908;

    @Override
    public void bloquear(){
        System.out.println("Bloqueando caja fuerte");
    }

    @Override
    public void desbloquear(){
        System.out.println("Desbloqueando caja fuerte");
    }

    public int getPwd() {
        return pwd;
    }
    public void setPwd(int pwd) {
        this.pwd = pwd;
    }

    public int getpwd() {
        return pwd;
    }
}
