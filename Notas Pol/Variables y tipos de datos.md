
Definir nombre Como Caracter
Definir edad Como Entero
Definir precio Como Real
Definir es_estudiante Como Logico

### Asignación de valores

nombre <- "Ana" 
edad <- 25 
precio <- 19.99
es_estudiante <- Verdadero

### Operadores aritméticos, de comparación y lógicos

Aritméticos

|Operador|Significado|Ejemplo|
|---|---|---|
|`+`|Suma|`5 + 3`|
|`-`|Resta|`7 - 2`|
|`*`|Multiplicación|`4 * 6`|
|`/`|División|`10 / 2`|
|`%` ó `MOD`|Módulo (resto de la división)|`10 MOD 3`|
Comparativos

|Operador|Significado|Ejemplo|
|---|---|---|
|`==`|Igual a|`a = b`|
|`<>` o `≠`|Distinto de|`a <> b`|
|`>`|Mayor que|`a > b`|
|`<`|Menor que|`a < b`|
|`>=`|Mayor o igual|`a >= b`|
|`<=`|Menor o igual|`a <= b`|
Lógicos

|Operador|Significado|Ejemplo|
|---|---|---|
|`&` / `Y`|Y (ambas condiciones)|`a > 3 Y b < 10`|
|`|`/`O`|O (una de las condiciones)|
|`~` / `NO`|Negación|`NO VERDADERO`|

## Estilos de escritura: PascalCase, camelCase y snake_case
|Estilo|Ejemplo|Explicación|Usado en|
|---|---|---|---|
|`camelCase`|`miVariable`|Si el nombre tiene varias palabras, la primera va en minúscula y las siguientes empiezan por mayúscula.|Java (variables, métodos)|
|`snake_case`|`mi_variable`|Todas las letras van en minúscula y las palabras se separan con guiones bajos.|Python (variables, funciones)|
|`PascalCase`|`NombreClase`|Cada palabra empieza por mayúscula, sin espacios ni guiones bajos.|Clases en ambos lenguajes|

## Estructuras condicionales

### Condicional `Si-Entonces`

Permite tomar decisiones en el programa según si se cumple o no una condición.

```
Si condicion Entonces
    instrucciones
SiNo
    otras instrucciones
FinSi
```

**Por ejemplo:**

“_Si el usuario es mayor de edad, puede entrar.”_

```
Leer edad
Si edad >= 18 Entonces
    Escribir "Mayor de edad"
SiNo
    Escribir "Menor de edad"
FinSi
```

> Este código evalúa si una persona es mayor o menor de edad según el valor introducido.

### Condicional múltiple `Según`

Evalúa diferentes posibles valores de una variable:

```
Segun variable Hacer
    valor1: 
      instrucciones
    valor2: 
      instrucciones
De Otro Modo:
    instrucciones por defecto
FinSegun
```

Por ejemplo:

_“Muestra un texto predefinido según la opción seleccionada por el usuario”_

```
Escribir "Elige una opción [1 | 2 | 3]"
Leer opcion

Segun opcion Hacer
    1: Escribir "Seleccionaste uno"
    2: Escribir "Seleccionaste dos"
    3: Escribir "Seleccionaste tres"
De Otro Modo:
    Escribir "Opción no válida"
FinSegun
```

> Este código actúa según el número introducido por el usuario.


## Bucles

### Bucle `Para`

Los bucles `Para`, permiten repetir instrucciones un número fijo de veces iterando según el paso definido.

```
Para i <- valor_inicial Hasta valor_final Con Paso paso
    instrucciones
FinPara
```

Por ejemplo:

_“Imprime los números del 1 al 5”_

```
Para i <- 1 Hasta 5 Con Paso 1
    Escribir i
FinPara
```

> Este bucle imprime los números del 1 al 5 con paso de 1 (o sea de 1 en 1).

### Bucle `Mientras`

Ejecuta instrucciones **mientras se cumpla una condición.**

```
Mientras condicion Hacer
    instrucciones
FinMientras
```

Por ejemplo:

_“Imprime los números del 1 al 5”_

```
i <- 1
Mientras i <= 5 Hacer
	Escribir i
	i <- i + 1
FinMientras
```

> Este código imprime los números del 1 al 5

### Bucle `Repetir`

Se ejecuta al menos una vez y repite hasta que se cumpla una condición

```
Repetir
    instrucciones
Hasta Que condicion
```

Por ejemplo:

_“Imprime los números del 1 al 5”_

```
i <- 1
Repetir
    Escribir i
    i <- i + 1
Hasta Que i > 5
```

> Imprime del 1 al 5, pero asegura ejecutar el bloque al menos una vez.

[[Ejercicios Prebootcamp]]

Crear un algoritmo que: 

- Define las variables `nombre` (carácter), `edad` (entero) y `es_estudiante` (lógico).
- Lee los valores correspondientes.
- Escribe un mensaje de saludo incluyendo el nombre.

Primero debemos establecer las variables, lo que define los valores clave para que el programa pueda ejecutar las lineas de código:

- Definir nombre Como Caracter;
- Definir edad Como Entero;
- Definir es_estudiante Como Lógico;

Ahora toca que el algoritmo reciba la información de las variables. Para ello usaremos "Escribir" y "Leer".

Una vez haya recibido los valores correspondientes, escribimos una nueva linea con el comando "Escribir". Añadimos el mensaje y entre parentesis (Verdadero/Falso)"

Según la opción que escribamos, el algoritmo nos mostrará el mensaje correspondiente a la opción que hayamos escrito.

