//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    PuertaMadera puerta = new PuertaMadera();
    CajaFuerte baul = new CajaFuerte();
    puerta.desbloquear();
    puerta.bloquear();

// 1. Creamos el Scanner fuera del bucle, arriba del todo
    Scanner teclado = new Scanner(System.in);

// 2. Corregimos la condición: i > 0 (mientras i sea mayor que cero, entra)
    for (int i = 3; i > 0; i--) {

        System.out.println("Indique contraseña numérica (Intentos restantes: " + i + ")");
        int pwd = teclado.nextInt();

        if (pwd == baul.getpwd()) { // Recuerda usar el getter si pwd es private
            baul.desbloquear();
            System.out.println("Caja fuerte abierta");
            break; // ¡TRUCO EXTRA! Si acierta, usamos 'break' para salir del bucle y que no siga pidiendo contraseñas
        } else {
            System.out.println("Contraseña incorrecta");
        }
    }
}

