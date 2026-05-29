# 10. Collections en Java

En esta clase se abordarán las siguientes temáticas:

- Collections:
  - List
    - LinkedList

    - ArrayList

  - Set
  - Queue
  - Deque
  - Map

<br>

---

---

<br>

## Collections

En Java, las "collections" (colecciones) se refieren a estructuras de datos que se utilizan para almacenar y organizar grupos de objetos. Estas estructuras de datos son fundamentales en la programación y son proporcionadas por la biblioteca estándar de Java en forma de clases e interfaces. Las "_collections_" permiten el almacenamiento, la manipulación y la gestión eficiente de datos, como listas de elementos, conjuntos, mapas y más.

### Jerarquía del Java Collections Framework

El **Java Collections Framework** se organiza de la siguiente manera:

- **`Iterable`** → interfaz base que permite recorrer colecciones con un bucle `for-each`.
- **`Collection`** → agrupa elementos individuales.
  - **`List`** → mantiene el orden de inserción y permite duplicados.
  - **`Set`** → no permite elementos duplicados.
  - **`Queue` / `Deque`** → estructura tipo cola o pila.
- **`Map`** → almacena pares clave-valor (no hereda de `Collection`).

![](./resources/collection-framework-diagram.png)

---

### List

List es una interfaz en Java que se utiliza para almacenar una colección de objetos en un orden específico. Representa (como lo dice su nombre) una LISTA de objetos. Dependiendo de cómo se organizan sus elementos, una lista puede ser de distintos tipos. Por ejemplo: LinkedList o ArrayList.

- **Orden:** Sí.
- **Duplicados:** Permitidos.
- **Acceso:** Secuencial o por índice.
- **Uso típico:** listas ordenadas de elementos, como listas de tareas o registros.

### LinkedList

LinkedList es una clase que implementa la interfaz principal List. Almacena elementos en una estructura de lista doblemente enlazada, es decir, una lista de objetos que se puede recorrer de diferente manera u orden. Es muy eficiente para inserciones o eliminaciones en cualquier parte de la lista, pero no tan eficiente para el acceso mediante índices. Su principal uso es en proyectos donde se realizan muchas inserciones o eliminaciones.

![](./resources/generic-linkedlist-java.jpg)

**Ejemplo de código**

```java
import java.util.LinkedList;

public class EjemploLinkedList {
    public static void main(String[] args) {
        // Crear una LinkedList de tipo String
        // Puede ser de una clase en particular también
        LinkedList<String> miLinkedList = new LinkedList<>();

        // Agregar elementos al final de la lista
        miLinkedList.add("Manzana");
        miLinkedList.add("Banana");
        miLinkedList.add("Cereza");

        // Agregar un elemento en una posición específica
        miLinkedList.add(1, "Uva");

        // Acceder a elementos por índice
        String fruta = miLinkedList.get(0); // "Manzana"

        // Eliminar un elemento por índice
        miLinkedList.remove(2); // Eliminará "Banana"

        // Tamaño de la LinkedList
        int tamaño = miLinkedList.size(); // Devolverá 3

        for (String elemento : miLinkedList) {
            System.out.println(elemento);
        }
    }
}
```

**Caso de uso:** listas de espera, colas de atención, estructuras dinámicas.

### ArrayList

Los **ArrayLists** en Java son una estructura de datos que se utiliza para almacenar una colección de elementos. Son flexibles y dinámicos, lo que significa que puedes agregar o eliminar elementos sin preocuparte por el tamaño inicial.

ArrayList utiliza un **array interno** para almacenar sus elementos. Esto significa que el acceso a elementos por índice es rápido, pero insertar o eliminar en el medio de la lista puede ser más costoso.

![](./resources/arraylist-diagram.png)

**Ejemplo de código**

```java
import java.util.ArrayList;

public class EjemploArrayList {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Banana");
        frutas.add("Cereza");

        System.out.println(frutas.get(0)); // "Manzana"

        frutas.remove(1); // Elimina "Banana"

        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
}
```

**Caso de uso:** almacenamiento de datos ordenados (carritos de compra, listas de reproducción).

---

### Set

Un **Set** es una colección que no permite elementos duplicados. Ideal cuando necesitas garantizar unicidad, como en el caso de identificadores o nombres de usuario.

- **Orden:** No garantizado (excepto en TreeSet).
- **Duplicados:** No permitidos.
- **Uso típico:** colecciones únicas de elementos.

**Principales implementaciones:**

- `HashSet`: rápido, sin orden garantizado.
- `LinkedHashSet`: mantiene el orden de inserción.
- `TreeSet`: ordena los elementos automáticamente.

**Ejemplo de código**

```java
import java.util.HashSet;

public class EjemploSet {
    public static void main(String[] args) {
        HashSet<String> paises = new HashSet<>();
        paises.add("España");
        paises.add("México");
        paises.add("España"); // Ignorado

        System.out.println(paises); // [España, México]
    }
}
```

**Caso de uso:** conjunto de usuarios únicos, validación de duplicados, etiquetas únicas.

---

### Queue y Deque

Las colas (`Queue`) y colas dobles (`Deque`) siguen un principio de **orden de acceso**:

- **Queue → FIFO (First In, First Out):** el primero en entrar es el primero en salir.  
   Ejemplo: cola de tareas, sistema de turnos.
- **Deque → FIFO o LIFO:** permite insertar y eliminar elementos tanto por el frente como por el final.  
   Ejemplo: pilas (último en entrar, primero en salir).

**Principales implementaciones:**

- `PriorityQueue`: ordena por prioridad.
- `ArrayDeque`: eficiente para operaciones de pila o cola.

**Ejemplo de código (Queue)**

```java
import java.util.ArrayDeque;
import java.util.Queue;

public class EjemploQueue {
    public static void main(String[] args) {
        Queue<String> cola = new ArrayDeque<>();
        cola.add("Tarea 1");
        cola.add("Tarea 2");
        cola.add("Tarea 3");

        System.out.println(cola.poll()); // "Tarea 1" (FIFO)
    }
}
```

**Ejemplo de código (Deque / LIFO)**

```java
import java.util.ArrayDeque;
import java.util.Deque;

public class EjemploDeque {
    public static void main(String[] args) {
        Deque<String> pila = new ArrayDeque<>();
        pila.push("A");
        pila.push("B");
        pila.push("C");

        System.out.println(pila.pop()); // "C" (LIFO)
    }
}
```

**Casos de uso:**

- `Queue`: colas de impresión, atención a clientes, procesamiento de eventos.
- `Deque`: historial de acciones (deshacer/rehacer), navegación hacia atrás/adelante.

---

### Map

Un **Map** es una estructura que almacena pares **clave–valor**, donde cada clave es única. Permite buscar valores rápidamente a partir de una clave, como en un diccionario.

- **Orden:** depende de la implementación.
- **Duplicados:** no permite claves duplicadas.
- **Acceso:** directo por clave.

**Principales implementaciones:**

- `HashMap`: rápido, sin orden.
- `LinkedHashMap`: mantiene el orden de inserción.
- `TreeMap`: ordena las claves automáticamente.

**Ejemplo de código**

```java
import java.util.HashMap;
import java.util.Map;

public class EjemploMap {
    public static void main(String[] args) {
        Map<String, Integer> edades = new HashMap<>();
        edades.put("Juan", 25);
        edades.put("María", 30);
        edades.put("Pedro", 22);

        System.out.println(edades.get("Juan")); // 25

        boolean existeAna = edades.containsKey("Ana"); // false
    }
}
```

**Caso de uso:** diccionarios, configuraciones, asociaciones clave-valor.

---

### Comparativa general

| Tipo      | Orden                | Duplicados    | Clave/Valor | Tipo de acceso          | Ejemplo             |
| --------- | -------------------- | ------------- | ----------- | ----------------------- | ------------------- |
| **List**  | Sí                   | Sí            | No          | Secuencial o por índice | Lista de alumnos    |
| **Set**   | No                   | No            | No          | Hash o árbol            | Usuarios únicos     |
| **Queue** | Sí                   | Sí            | No          | FIFO                    | Cola de impresión   |
| **Deque** | Sí                   | Sí            | No          | FIFO / LIFO             | Pila deshacer       |
| **Map**   | Según implementación | Claves únicas | Sí          | Por clave               | Agenda de contactos |

---

> 📂 [Volver al índice](./README.md)
