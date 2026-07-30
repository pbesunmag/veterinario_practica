//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Album miDisco = new Album("Canciones de Pol");

Cancion c1 = new Cancion("Fear no Slice", 176);
Cancion c2 = new Cancion("Fiesta Pagana", 228);

miDisco.añadirCancion(c1);
miDisco.añadirCancion(c2);

miDisco.mostrarDuracionTotal();

    }

