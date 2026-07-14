## Ejercicio Nº 1 - Collections, Clases Abstractas e Interfaces

Un **sistema de gestión de vehículos** necesita ser desarrollado para su futura implementación en una tienda de venta de autos. Se requiere el uso de **clases abstractas** e **interfaces** para modelar este sistema.

a) **Clase Abstracta Vehiculo:**

Crea una clase abstracta llamada `Vehiculo` con los siguientes atributos: `id`, `placa`, `marca`, `modelo`, `anio`, `costo`.

Establecer un método abstracto para **calcular la antigüedad del vehículo**.

b) **Interfaces:**

Crea dos interfaces:

- `Electrico`: con el método abstracto `cargarEnergia()`

- `Combustion`: con el método abstracto `recargarCombustible()`

En ambos casos, cuando se implementen en sus respectivas clases, deben imprimir un mensaje indicando el tipo de recarga que está realizando.

c) **Clase Auto:**

Crea una clase `Auto` que herede de `Vehiculo` e **implemente la interfaz** `Electrico`.

Agrega atributos específicos para los autos eléctricos, como `capacidadBateria` (en mAh) y `autonomia` (en horas).

Implementa los métodos abstractos de la clase abstracta `Vehiculo` y los de la interfaz `Electrico`.

d) **Clase Camioneta:**

Crea una clase `Camioneta` que **herede de** `Vehiculo` e **implemente la interfaz** `Combustion`.

Agrega atributos específicos para las camionetas de combustión, como `capacidadTanque` y `consumoCombustible`.

Implementa los métodos abstractos de la clase abstracta y los de la interfaz.

e) **Clase Moto:**

Crea una clase `Moto` que **herede de** `Vehiculo` e **implemente la interfaz** `Combustion`.

Agrega atributos específicos para las motos de combustión, como `cilindrada` y `tipoMotor`.

Implementa los métodos abstractos de la clase abstracta y los de la interfaz.

f) **Main:**

En el programa principal:

- Crea objetos de diferentes tipos de vehículos (`Auto`, `Camioneta`, `Moto`).

- Añádelos a un `ArrayList` de tipo `Vehiculo`.

- Muestra la información de cada vehículo, incluyendo el **cálculo de la antigüedad** y la **recarga** (energía o combustible) correspondiente.

g) **Polimorfismo:**

Recorrer el `ArrayList` de vehículos y muestra la información de cada uno aplicando **polimorfismo**.

**Nota:** _Recuerda que la **antigüedad de un vehículo** se calcula restando al año actual, el año de fabricación del auto. Por ejemplo: 2026 - 2018= 8 años de antigüedad_

<br>

## Ejercicio Nº 2 - Collections - (Extra/Opcional)

Un administrador de una **tienda de electrónica** necesita un programa para gestionar los **productos** en su inventario.

Para ello, crea una clase `Producto` con los siguientes atributos:

`codigo`, `nombre`, `marca`, `tipo`, `precioCosto`, `precioVenta`, `cantidadStock`.

A partir de esto, realiza las siguientes acciones:

a) Crea 10 objetos de tipo `Producto` con valores representativos (ej.: teléfono, laptop, auriculares, cargador, tablet, etc.).

b) Guarda estos objetos en un `ArrayList`.

c) Recorre el `ArrayList` y determina el **producto con el mayor precio de venta**.

d) Recorre el `ArrayList` y determinar el **producto con el menor precio de costo**.

e) Elimina el producto que se encuentra en la **posición 5** del `ArrayList`.

f) Determina el producto con **mayor cantidad en stock**, descuéntale **3 unidades** y actualiza el registro.

g) Luego de cada operación, muestra por consola un **mensaje informativo** con el resultado.
