# 03. Sintaxis básica Java

En esta clase se abordarán las siguientes temáticas:

- **Variables y Tipos de datos**
- **Casteo en Java**
- **Operadores clásicos**
- **Operadores de Lectura y Escritura**

<br>

---

---

<br>

## Variables y Tipos de datos

Como en todo lenguaje de programación, en Java, las variables son contenedores en memoria que se utilizan para almacenar datos. Cada variable tiene un tipo de dato específico que, justamente, determina o establece qué pueden guardar/almacenar dentro cada una de estas variables.

Los nombres de variables cumplen con una serie de normas para sus nombres:

- **No** pueden contener símbolos especiales salvo guion bajo `_` (la ñ es considerado un símbolo especial, por lo que tampoco podría contener dicha letra).
- **No** pueden empezar con un número o símbolo su nombre (siempre con una letra).
- **No** pueden contener espacios (son considerados caracteres especiales)

Los tipos de datos en Java se dividen en dos categorías principales: **tipos de datos primitivos** y **tipos de datos de referencia**.

<br>

### Tipos de datos primitivos

Los tipos de datos primitivos representan valores simples y se almacenan directamente en la memoria. Entre los más importantes se encuentran:

- **byte:** Un tipo de dato de 8 bits que puede almacenar valores enteros en el rango de -128 a 127.
- **short:** Un tipo de dato de 16 bits que puede almacenar valores enteros en un rango más amplio que byte.
- **int:** Un tipo de dato de 32 bits que puede almacenar valores enteros en un rango aún más amplio.
- **long:** Un tipo de dato de 64 bits que se utiliza para almacenar valores enteros muy grandes.
- **float:** Un tipo de dato de 32 bits que se utiliza para representar números de punto flotante con precisión limitada.
- **double:** Un tipo de dato de 64 bits que se utiliza para representar números de punto flotante con mayor precisión.
- **char:** Un tipo de dato de 16 bits que se utiliza para almacenar un único carácter Unicode.
- **boolean:** Un tipo de dato que representa valores booleanos, es decir, true o false.

<br>

### Tipos de datos de referencia

Los tipos de datos referencia, indican que vamos a trabajar con instancias de clases, no con tipos primitivos. De esta manera, una variable de tipo referencia establece una conexión hacia un objeto, y a través de esta conexión podemos acceder a sus métodos y atributos (estos conceptos los veremos más adelante).

Algunos ejemplos de tipos de datos de referencia en Java son:

- **String:** Se utiliza para almacenar cadenas de caracteres.
- **Clases personalizadas:** Puedes crear tus propias clases para representar datos personalizados.
- **Colecciones**: Se utilizan para almacenar colecciones de elementos del mismo tipo.
- **Interfaces:** Se utilizan para definir métodos/funciones que deben ser implementados por las clases que los utilizan.
- **Tipos de datos enumerados (enum):** Se utilizan para definir un conjunto de valores constantes.

<br>

### Declaración e inicialización de variables

Para declarar una variable en Java, debes especificar su tipo de dato y un nombre. Es importante recordar que las variables deben **declararse antes de ser utilizadas**, y los tipos de datos deben **coincidir con los valores que se les asignan**.

La inicialización de valores se realiza generalmente mediante el símbolo de asignación "=" donde por lo general los tipos de datos primitivos se inicializan con un valor por defecto, mientras que las variables de referencia se inicializan con `null` si no se les asigna un valor. ¡Veamos un ejemplo de código!

```java
  int edad = 35;
  double altura = 1.80;
  char letra =’a’;
  boolean bandera = false;
  String cadena = “Hola mundo”;
```

> ⚠️ **IMPORTANTE: No olvides estas características de la sintaxis de Java**
>
> - Fuertemente tipado
> - Todas las líneas terminan en `;`
> - Las estructuras comienzan y terminan con llaves `{}`
> - Reglas para nombres de variables

<br>

## Casteo en Java

El **casteo** en Java es el proceso de convertir un tipo de dato en otro. Se utiliza cuando necesitas tratar un valor de un tipo como si fuera de otro tipo. Java distingue entre dos tipos de casteo:

1. **Casteo implícito (widening)**:
   - Ocurre automáticamente cuando se convierte un tipo de dato más pequeño a uno más grande (por ejemplo, de `int` a `long`).
   - No hay pérdida de información.

2. **Casteo explícito (narrowing)**:
   - Requiere que el programador indique explícitamente la conversión, ya que puede haber pérdida de información (por ejemplo, de `double` a `int`).

<br>

### Posibles errores

- **`ClassCastException`**: Ocurre cuando se intenta castear un objeto a una clase de la que no es instancia. Por ejemplo, intentar castear un objeto `String` a un objeto `Integer`.
- **`NumberFormatException`**: Ocurre al intentar convertir una cadena a un tipo numérico (como `int` o `double`) si la cadena no tiene el formato adecuado.
- **Pérdida de precisión**: Al castear de un tipo de dato más grande a uno más pequeño, se puede perder información. Por ejemplo, al castear un `double` a un `int`, se pierden los decimales.

<br>

### Ejemplo de Casteo

```java
public class CasteoEjemplo {
    public static void main(String[] args) {
        // Casteo implícito (widening)
        int numeroEntero = 100;
        double numeroDouble = numeroEntero; // Conversión automática
        System.out.println("Número double: " + numeroDouble);

        // Casteo explícito (narrowing)
        double numeroDecimal = 3.14;
        int numeroTruncado = (int) numeroDecimal; // Conversión manual
        System.out.println("Número truncado: " + numeroTruncado);

        // Convertir un número a String
        int numero = 123;
        String numeroTexto = String.valueOf(numero);
        System.out.println("Número en texto: " + numeroTexto);

        // Convertir un String a int
        String texto = "456";
        int numeroConvertido = Integer.parseInt(texto);
        System.out.println("Número convertido: " + numeroConvertido);
    }
}
```

<br>

### Resumen

- **Casteo implícito**: Se realiza automáticamente cuando no hay pérdida de datos.
- **Casteo explícito**: Se realiza manualmente y puede implicar pérdida de datos.
- **Conversión entre String y números**: Se usa `String.valueOf()` para convertir números a texto y `Integer.parseInt()` para convertir texto a números.
  <br>

## Operadores clásicos

<br>

En Java, los operadores son símbolos especiales que se utilizan para realizar operaciones entre variables y valores. Se utilizan, generalmente, en expresiones para realizar cálculos, comparaciones y otras tareas. Los principales tipos de operadores en Java son:

- **Operadores aritméticos:** Se utilizan para realizar operaciones matemáticas en números.
  `+`: Suma dos números.
  `-`: Resta dos números.
  `*`: Multiplica dos números.
  `/`: Divide un número entre otro.
  `%`: Calcula el residuo de la división (operador módulo).

<br>

- **Operadores de asignación:** Se utilizan para asignar valores a variables.
  `=`: Asigna un valor a una variable.
  `+=`, `-=`, `*=`, `/=`, `%=`: Realizan una operación aritmética y luego asignan el resultado a una variable.
  **Por ejemplo:**

```java
int suma = 35 + 2;
double division = 20 / 6 ;
int resta = 120 - 43;
double multiplicacion = 1.50 * 2;
```

<br>

- **Operadores de comparación o relacionales:** Se utilizan para comparar valores y devuelven, como resultado, un valor booleano: **true** o **false**
  `==`: Comprueba si dos valores son iguales.
  `!=`: Comprueba si dos valores son diferentes.
  `<`: Comprueba si un valor es menor que otro.
  `<=`: Comprueba si un valor es menor o igual que otro.
  `>`: Comprueba si un valor es mayor que otro.
  `>=`: Comprueba si un valor es mayor o igual que otro.
  `equals`: Función especial para comparar Strings

<br>

- **Operadores condicionales o lógicos:** Se utilizan para combinar expresiones booleanas.
  `&&` (AND): Devuelve `true` si ambas expresiones son `true`.
  `||` (OR): Devuelve `true` si al menos una de las expresiones es `true`.
  `!` (NOT): Niega el valor de una expresión.

<br>

> **💡Nota:** Tanto operadores de comparación como lógicos los veremos en mayor detalle cuando abordemos estructuras condicionales o selectivas.

---

<br>

## Operadores de Lectura y Escritura

<br>

En **Java**, para la lectura y escritura de datos, se utilizan generalmente para la lectura de datos por teclado la clase `Scanner` y para mostrarlos por pantalla el método especial `System.out.println()`.

> **💡Nota:** Aún no vimos el concepto de "Clase", sin embargo, ¡Tranqui! Por el momento utilizaremos las características mencionadas sin profundizar en dicho concepto, pero más adelante abordaremos con todo el mismo.

<br>

### Lectura de datos con Scanner

La clase `Scanner` se utiliza para leer datos desde la entrada estándar (generalmente el teclado) o desde otros flujos de entrada. Para utilizar Scanner, primero debes importar la clase y luego crear una instancia de ella.

La clase Scanner utiliza diferentes métodos/funciones llamadas “next” dependiendo del tipo de dato que pretenden leer por teclado o el sistema de entrada elegido. A continuación especificamos algunos de ellos:

- **next():** Lee la siguiente cadena de caracteres hasta encontrar un espacio en blanco o un salto de línea. Devuelve la cadena leída.
- **nextLine():** Lee la siguiente línea completa de texto, incluyendo espacios en blanco y caracteres especiales. Devuelve la línea como una cadena de caracteres.
- **nextInt():** Lee el siguiente valor entero (número sin decimales) en la entrada. Si la entrada no es un número entero válido, se producirá una excepción.
- **nextDouble():** Lee el siguiente valor decimal (número con decimales) en la entrada. Si la entrada no es un número decimal válido, se producirá una excepción.
- **nextBoolean():** Lee el siguiente valor booleano (true o false) en la entrada. A menudo se utiliza para leer respuestas de sí/no.
- **nextByte():** Lee el siguiente valor como un byte.
- **nextShort():** Lee el siguiente valor como un short.
- **nextLong():** Lee el siguiente valor como un long.
- **nextFloat():** Lee el siguiente valor como un float

<br>

**Por ejemplo:**

```java
import java.util.Scanner; // Importamos la clase Scanner

public class LecturaConScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos una instancia de Scanner

        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine(); // Leemos una línea de texto
        System.out.println("Hola, " + nombre);

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt(); // Leemos un número entero
        System.out.println("Tienes " + edad + " años.");

        scanner.close(); // Cierra el scanner cuando ya no se necesita. Esto es OPCIONAL
    }
}
```

<br>

### Escritura de datos con System.out.println()

La función `System.out.println()` se utiliza para escribir datos en la salida estándar (generalmente la consola). Puedes usar esta función para imprimir mensajes, resultados o cualquier otro tipo de información en la consola.

**Por ejemplo:**

```java
public class EscrituraConSystemOut {
    public static void main(String[] args) {

        int suma = 35 + 2;
        System.out.println (“El resultado de la suma es: ” + suma);
    }
}
```

## Ejercicios prácticos

- Crea un nuevo proyecto Java.
- Escribe una clase Java simple.
- Usa los atajos de teclado.
- Configura un punto de interrupción y depura tu código.

---

<br>

## Material complementario

<br>

### Material teórico complementario

A continuación te dejamos material de referencia en formato video que creemos que puede serte de ayuda para reforzar los temas abordados en clase:

- [Introducción a Java y la JVM](https://youtu.be/E8weQyNVWug?si=EQ_u1cqn40HQFQsD)
- [¿Qué es Java y qué es necesario para programar en este lenguaje?](https://youtu.be/6q7wHs6cH6Y?si=goo41iLVXMcV-Xah)
- [Tipos de datos y Variables](https://youtu.be/l2mLP7P3jx4?si=5hJIcO0JvfL7FAet)
- [Operadores Aritméticos](https://youtu.be/s--BIoXW2AE?si=vuS1N0EbyQ3HVIjy)
- [Operadores en Java + Ejemplo](https://youtu.be/Fswl6scN9cY?si=l6gr-GXE3Qi_5ZVP)

<br>

### Ejercicios prácticos complementarios

¿Te has quedado con ganas de más? ¿Quieres probar hacer un ejercicio práctico? A continuación te dejamos una serie de propuestas de ejercicios prácticos que creemos que te pueden ser útiles para practicar.

- [Ejercicio Intercambio de Valores en Java](https://youtu.be/dGw8A4wuTHA?si=nssbroPzcovIlmQF)
- [Ejercicio suma de números](https://youtu.be/TGfyjTSCGVc?si=jPUG6jVDKWo5FF-s)

---

> 📂 [Volver al índice](./README.md)
