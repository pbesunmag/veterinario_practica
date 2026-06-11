# 09. Programación Orientada a Objetos Avanzada

<br>

## Interfaces

Una interfaz es un tipo de referencia independiente que define un contrato que otras clases pueden implementar. Las interfaces permiten "simular" un concepto que no es posible en Java de forma nativa, que es la "herencia múltiple", dado que una clase puede implementar varias interfaces al mismo tiempo.

<br>

### Características de las Interfaces

- Se definen con la palabra clave `interface`.
- No pueden contener atributos de istancia.
- Puede declarar constantes, que implícitamente son `public static final`

```java
interface Config {
    int MAX_USERS = 100; // equivale a public static final int MAX_USERS = 100;
}
```

- Desde Java 8 puede contener:
  - métodos abstractos (los tradicionales),
  - métodos default con implementación,
  - métodos static con implementación
- Desde Java 9 puede contener:
  - métodos private para reutilizar código interno entre métodos default y static.

```java
interface Saludo {
    void hola(); // abstracto

    default void despedida() {
        System.out.println("Adiós");
    }

    static void info() {
        System.out.println("Información");
    }

    private void ayuda() {
        // uso interno
    }
}
```

<br>

[![](./resources/interfaces-screenshot.png)](https://youtu.be/hfwtzjOhvKk)

<br>

## final

En Java, la palabra clave final se utiliza para indicar que algo no puede cambiar. Cuando se aplica a:

- una variable, su valor no puede modificarse una vez asignado
- un método, impide que las clases hijas lo sobrescriban
- una clase, evita que pueda ser heredada
  El uso de final ayuda a escribir código más seguro, predecible y fácil de mantener, ya que deja explícito qué partes del programa son inmutables por diseño.

<br>

## Enumeraciones (Enums)

Las **enumeraciones** en Java son un tipo especial de clase que representa un conjunto fijo de constantes.

### Características de los Enums

- Se definen con la palabra clave `enum`.
- Son `final`, lo que significa que no pueden ser extendidos.
- Pueden contener atributos, métodos y constructores.
- Se utilizan comúnmente para representar estados o categorías fijas.

### Ejemplo de un Enum

```java
enum Dia {
    LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
}

public class TestEnum {
    public static void main(String[] args) {
        Dia diaActual = Dia.LUNES;
        System.out.println("Hoy es: " + diaActual);
    }
}
```

<br>

## Clases Abstractas

Una clase abstracta es una clase especial en Java que tiene la principal característica de que no puede ser instanciada directamente. Esto quiere decir, que no se pueden crear objetos a partir de ella. Se utiliza como una plantilla o modelo para crear otras clases derivadas. Las clases abstractas pueden contener métodos abstractos (sin cuerpo/implementación) y métodos concretos (con implementación de código).

Entre las principales características de las clases abstractas tenemos:

- **Palabra clave abstract:** Se deben declarar como abstractas usando la palabra clave abstract antes de la palabra clave class.
- **Métodos abstractos:** Puede tener tanto métodos abstractos como métodos implementados.
- **Herencia:** Las clases hijas que sean concretas deben implementar todos los métodos abstractos heredados. Si una subclase también se declara abstract, puede dejar algunos o todos esos métodos sin implementar.
- No pueden ser instanciadas directamente.
- Pueden contener atributos y constructores.

<br>

**Ejemplo de una Clase Abstracta Figura**

```java
abstract class Figura {
    abstract double calcularArea();
}

class Circulo extends Figura {
    private double radio;

    Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    double calcularArea() {
        return Math.PI * radio * radio;
    }
}
```

<br>

**Ejemplo de una Clase Abstracta Vehículo**

```java
public abstract class Vehiculo {
    String marca;

    public Vehiculo(String marca) {
        this.marca = marca;
    }

//métodos abstractos (sin implementación)
    public abstract void arrancar();
    public abstract void detener();

//método implementado
    public void limpiarParabrisas() {
      System.out.println("Limpiando parabrisas");
    }
}
```

**Extensión Auto**

```java
public class Auto extends Vehiculo {

private String placa;
private String modelo;

    // Constructor que llama al constructor de la clase madre/padre
    public Auto(String marca) {
        super(marca);
    }

    // Implementación del método 'arrancar'
    @Override
    public void arrancar() {
        System.out.println("El auto" + marca + " está arrancando.");
    }

    // Implementación del método 'detener'
    @Override
    public void detener() {
        System.out.println("El auto " + marca + " se está deteniendo.");
    }

    //como el método limpiar parabrisas ya está implementado, no es necesario especificarlo acá sino que se accede simplemente a el mediante la "herencia"
}
```

<br>

[![](./resources/clases-abstractas-screenshot.png)](https://youtu.be/I4o7fvSQvBA)

<br>

### Diferencias entre clases abstractas e interfaces

[![](./resources/clase-abstracta-vs-interfaces-screenshot.png)](https://youtu.be/Id3kTuEPB_s)

<br>

### ¿Cuándo elegir clases abstractas y cuando interfaces?

[![](./resources/clase-abstracta-vs-interface-2-screenshot.png)](https://youtu.be/riGDna9zme4)

Una regla práctica que suele funcionar bien es la siguiente:

- Usa una interfaz cuando quieras definir un contrato: es decir, especificar qué debe hacer una clase, sin imponer cómo debe hacerlo.
- Usa una clase abstracta cuando quieras compartir código o estado común entre varias clases relacionadas.

#### Usa una interfaz cuando hablas de capacidades

Por ejemplo, si varias clases pueden enviar notificaciones:

```java
public interface Notificador {
    void enviar(String mensaje);
}
```

Luego cada clase implementa el comportamiento a su manera:

```java
public class EmailNotificador implements Notificador {
    @Override
    public void enviar(String mensaje) {
        // enviar por email
    }
}

public class SmsNotificador implements Notificador {
    @Override
    public void enviar(String mensaje) {
        // enviar por SMS
    }
}
```

No importa de qué "familia" sean las clases; lo importante es que cumplen el contrato Notificador.

#### Usa una clase abstracta cuando compartes una base común

Imagina distintos tipos de empleados:

```java
public abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public void fichar() {
        System.out.println(nombre + " ha fichado.");
    }

    public abstract double calcularSalario();
}
```

Las subclases heredan tanto el atributo nombre como el método fichar():

```java
public class Programador extends Empleado {
    @Override
    public double calcularSalario() {
        return 3000;
    }
}
```

#### Un ejemplo muy típico

Supón que tienes Perro, Gato y Pájaro.

- Si todos comparten propiedades como nombre o edad y lógica común, una clase abstracta Animal tiene sentido.
- Si además algunos pueden volar, puedes crear una interfaz Volador:

```java
public abstract class Animal {
    protected String nombre;
}

public interface Volador {
    void volar();
}

public class Pajaro extends Animal implements Volador {
    @Override
    public void volar() {
        System.out.println("Estoy volando");
    }
}
```

Pregúntate:

- ¿Estoy describiendo lo que una clase es? → normalmente una clase abstracta (Perro es un Animal).
- ¿Estoy describiendo algo que una clase puede hacer? → normalmente una interfaz (Pájaro puede Volar, una impresora puede Imprimir, un servicio puede Autenticarse).

En el desarrollo moderno con Java, es frecuente preferir interfaces para definir APIs y contratos, y reservar las clases abstractas para los casos en los que realmente existe código o estado común que merece ser reutilizado.

<br>

## Clases dentro de Clases

Java permite definir **clases anidadas** dentro de otras clases. Estas clases pueden ser de diferentes tipos:

<br>

### Tipos de Clases Anidadas

1. **Clases Internas**: Definidas dentro de otra clase.
2. **Clases Estáticas Internas**: Usan `static` y no dependen de una instancia externa.
3. **Clases Locales**: Definidas dentro de un método.
4. **Clases Anónimas**: Clases sin nombre que se crean para ser utilizadas inmediatamente.

<br>

### Ejemplo de Clase Interna

```java
class Externa {
    class Interna {
        void mostrar() {
            System.out.println("Soy una clase interna");
        }
    }
}

public class TestInterna {
    public static void main(String[] args) {
        Externa externa = new Externa();
        Externa.Interna interna = externa.new Interna();
        interna.mostrar();
    }
}
```

<br>

## Materiales/ejercicios prácticos complementarios

- [Interfaces con figuras geométricas](https://youtu.be/VMbt-Zc5OZs?si=1KTg0lO99CUu7ux0)
- [Interfaces y clases abstractas con seres vivos](https://youtu.be/J2aXYUA1h20?si=ZAbi2wgVpxDt5agH)
- [Clases abstractas e interfaces con Pokemon](https://youtu.be/O3hKxRLkLVU?si=JF6pgvJY9CiY530d)

---

> 📂 [Volver al índice](./README.md)
