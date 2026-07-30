package empresa;

/*
* En esta versión usaremos:
    Una interfaz (Pagable) para definir el contrato de cálculo de salario.
    Una clase abstracta (Empleado) que implementa la interfaz y comparte código común.
    Clases concretas (Desarrollador, Gerente) que extienden la clase abstracta y personalizan el comportamiento.
*

        | Concepto                         | Dónde se aplica                                        | Qué aporta                                                                           |
        | -------------------------------- | ------------------------------------------------------ | ------------------------------------------------------------------------------------ |
        | **Interfaz (`Pagable`)**         | Define el contrato `calcularSalario()`                 | Separa completamente la definición del comportamiento de su implementación.          |
        | **Clase abstracta (`Empleado`)** | Implementa parte común                                 | Permite compartir código (nombre, salario base, etc.) sin instanciarse directamente. |
        | **Encapsulamiento**              | Atributos privados con getters/setters                 | Protege los datos internos.                                                          |
        | **Polimorfismo**                 | Lista `List<Empleado>` y metodo `mostrarInformacion()` | Cada subclase calcula su salario de forma diferente.                                 |
        | **Herencia**                     | `Desarrollador` y `Gerente` extienden `Empleado`       | Reutilizan código y añaden su propia lógica.                                         |

Ampliar el ejemplo anterior para incluir:

        Una segunda interfaz, Reportable, que define un método generarReporte().
        Que cada tipo de empleado genere un reporte personalizado (texto con su información).
        Que Empresa los trate a todos de manera uniforme.

*/

public class Empresa {
    public static void main(String[] args) {
        // definir dos desarrolladores
        Desarrollador d1 = new Desarrollador("Marco", 2000, 10);
        Desarrollador d2 = new Desarrollador("Luca", 1500, 5);
        // definir un gerente
        Gerente g1 = new Gerente("Anna", 2500, 500);
        // guardar los empleados en un vector
        Empleado[] empleados = {d1, d2, g1};
        // recorrer el vector y para cada empleado:
        for(Empleado empleado : empleados){
            // generar y visualizar el reporte
            System.out.println(empleado.generarReporte());
            // mostrar la información
            empleado.mostrarInformacion();
            System.out.println("------------------------------");
        }
    }
}

/*
Podrías fácilmente añadir más tipos de empleados, por ejemplo:

    class Vendedor extends Empleado {
        private double comision;
        // ...
    }


sin tocar nada del resto del sistema.
Eso demuestra que el diseño es abierto para extenderse, cerrado para modificarse (principio OCP de SOLID).

OCP = Open/Closed Principle
→ En español: Principio de Abierto/Cerrado.

Se formula así:

“Las clases deben estar abiertas para extensión, pero cerradas para modificación.”
💡 Traducción práctica

Abierta para extensión:
Puedes añadir nuevo comportamiento o funcionalidades sin tocar el código existente.

Cerrada para modificación:
No deberías tener que editar el código de una clase ya probada y estable cada vez que haya un nuevo requerimiento.

Sin aplicar OCP:
class CalculadoraSalario {
    public double calcular(Empleado e) {
        if (e.getTipo().equals("Desarrollador")) {
            return e.getSalarioBase() + e.getHorasExtra() * 25;
        } else if (e.getTipo().equals("Gerente")) {
            return e.getSalarioBase() + e.getBono();
        }
        return e.getSalarioBase();
    }
}


👉 Cada vez que se añade un nuevo tipo de empleado (por ejemplo, Vendedor),
tienes que abrir y modificar esta clase, añadiendo un nuevo if.

Eso rompe el principio OCP porque la clase no está cerrada a modificaciones.

*/
