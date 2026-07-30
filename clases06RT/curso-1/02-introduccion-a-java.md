# 02. Introducción a Java

En esta clase se abordarán las siguientes temáticas:

- **Historia de Java**
- **Introducción a Java**
- **Java SE (Standard Edition)**
- **Java EE (Enterprise Edition)**
- **Jakarta EE (actual)**

<br>

---

---

<br>

## Historia de Java

<br>

### Los Orígenes de Java (1991-1995)

Java nació en 1991 como el Proyecto Oak en Sun Microsystems. Inicialmente, fue diseñado para dispositivos electrónicos embebidos y de consumo.

<br>

### El Equipo Verde

El "Equipo Verde", liderado por James Gosling, junto con Mike Sheridan y Patrick Naughton, creó un lenguaje orientado a objetos similar a C++.

<br>

### La Transición a Java

En 1995, Sun Microsystems renombró Oak como Java y lanzó la versión 1.0. Se popularizó gracias al navegador HotJava y el uso de applets.

<br>

### La Era de Sun Microsystems (1995-2010)

Java se consolidó gracias a su lema "Escribe una vez, ejecuta en cualquier lugar". Algunas versiones clave:

- **Java 1.2 (1998)**: Introdujo la plataforma Java 2 (J2SE, J2EE, J2ME).

- **Java 5.0 (2004)**: Incorporó genéricos, anotaciones y mejoras en el lenguaje.

- **Java 6 (2006)**: Mejoras de rendimiento y estabilidad.

<br>

### La Era de Oracle (2010-Presente)

En 2010, Oracle adquirió Sun Microsystems y continuó la evolución de Java.

Históricamente, Java ha sido gratuito para la mayoría de los usos. Sin embargo, en 2019 Oracle cambió su modelo de licenciamiento para Java SE, introduciendo suscripciones comerciales para ciertos usos empresariales.

A pesar de esto, siguen existiendo versiones gratuitas como OpenJDK, que es una implementación de código abierto de Java y una alternativa totalmente válida para desarrollo y producción.

Versiones clave:

- Java 8 (2014): Expresiones lambda y API Stream.

- Java 11 (2018): Versión de soporte a largo plazo (LTS).

- Java 17 (2021): Versión LTS importante.

- Java 21 (2023): Versión LTS con mejoras en concurrencia (Project Loom).

- Java 25 (2025): Última versión LTS.

<br>

## Introducción a Java

### ¿Qué es Java?

**Java** es un _lenguaje de programación_ muy popular y versátil que se utiliza para desarrollar una amplia variedad de aplicaciones, desde aplicaciones de escritorio hasta aplicaciones web y aplicaciones móviles.
Java es ampliamente utilizado en aplicaciones empresariales, desarrollo web, aplicaciones móviles (Android), juegos y sistemas embebidos.

<img src="./resources/logo-java.jpg" alt="Logo Java" style="width:30%;">

<br>

Caracteristicas:

- **Orientado a objetos**: Favorece la reutilización y el mantenimiento del código.
- **Independiente de plataforma**: Gracias a la JVM, el mismo código puede ejecutarse en Windows, macOS o Linux.
- **Seguro y robusto**: Posee manejo automático de memoria y detección de errores en tiempo de ejecución.
- **Multihilo**: Permite la ejecución simultánea de tareas en un programa.

### Ciclo de ejecución

Lo que hace que **Java** sea especial es su capacidad para funcionar en diferentes plataformas, lo que se conoce como "portabilidad". Esto significa que un programa Java escrito en una computadora puede ejecutarse en otras computadoras con diferentes sistemas operativos sin necesidad de modificaciones importantes.

**Java** se basa en el concepto de **"máquina virtual" (VM)**, lo que significa que el código Java se compila en un formato intermedio llamado "bytecode", que puede ser ejecutado por la máquina virtual Java en lugar de depender directamente del hardware de la computadora. Esto facilita la portabilidad y la seguridad, ya que la VM controla la ejecución del programa y evita que este tenga acceso directo al hardware.

<img src="./resources/cicloDeVidaJava.png" alt="Ciclo de ejecución Java" width="50%">

### ¿Por qué aprender Java?

Estudiar y desarrollar en Java es una excelente opción en el mundo de la programación por una serie de razones que hacen que este lenguaje de programación sea una elección sólida y valiosa.

Entre las muchas ventajas que brinda Java como opción de lenguaje de programación se pueden destacar las siguientes:

- **Versatilidad**: Java es un lenguaje de programación versátil que se utiliza en una amplia variedad de aplicaciones, desde desarrollo web hasta aplicaciones móviles, aplicaciones empresariales y sistemas embebidos. Esto significa que al aprender Java, estás adquiriendo habilidades que son útiles en una variedad de campos y proyectos.

- **Portabilidad**: Java es conocido por su capacidad de escribir código una vez y ejecutarlo en cualquier lugar (WORA - Write Once, Run Anywhere). Gracias a la máquina virtual Java (JVM), los programas Java pueden ser ejecutados en diferentes plataformas sin necesidad de reescribir el código, lo que simplifica el desarrollo y la distribución de software multiplataforma.

- **Comunidad activa y abundante documentación**: Java tiene una comunidad de desarrolladores muy grande y activa. Esto significa que hay una abundante cantidad de recursos en línea, tutoriales, foros y bibliotecas de código abierto disponibles para ayudarte a aprender y resolver problemas.

- **Seguridad**: Java está diseñado con un enfoque en la seguridad, lo que lo hace ideal para el desarrollo de aplicaciones empresariales y sistemas críticos. La plataforma Java incluye medidas de seguridad incorporadas, como el gestor de seguridad, la verificación de tipos y la administración de permisos.

- **Escalabilidad y rendimiento**: Java se destaca en aplicaciones de alta carga y rendimiento, como servidores web, sistemas de gestión de bases de datos y aplicaciones empresariales. La capacidad de Java para gestionar múltiples hilos y su amplia gama de bibliotecas y frameworks de alto rendimiento hacen que sea una elección sólida para proyectos de gran envergadura.

- **Mercado laboral**: Java es uno de los lenguajes de programación más populares y ampliamente utilizados en la industria. Esto significa que hay una gran demanda de desarrolladores Java en el mercado laboral, lo que puede traducirse en oportunidades de empleo y potencial de crecimiento profesional.

- **Salarios competitivos**: Debido a la demanda y la especialización requerida para trabajar con Java en proyectos críticos, los desarrolladores de Java suelen recibir **salarios MUY competitivos** en la industria.

- **Madurez y estabilidad**: Java es un lenguaje maduro con décadas de desarrollo y mejoras continuas. Esto garantiza la estabilidad de las aplicaciones a largo plazo y la disponibilidad de recursos y soporte.

- **Ecosistema de herramientas**: Java cuenta con un rico ecosistema de herramientas de desarrollo, como Eclipse, IntelliJ IDEA, y NetBeans, que facilitan la escritura, depuración y pruebas de aplicaciones Java.

<br>

## Java SE (Standard Edition)

**Java SE es la base de todo Java.**

Incluye lo esencial para programar en Java:

- El lenguaje Java
- La JVM (Java Virtual Machine)
- Las librerías estándar (`java.lang`, `java.util`, `java.io`, etc.)
- APIs básicas como:
  - Colecciones
  - Concurrencia
  - I/O
  - Networking
  - JDBC

### Se usa para:

- Aplicaciones de consola
- Aplicaciones de escritorio
- Servicios simples
- Backend básico
- Programación general en Java

👉 **Cuando instalas un JDK, estás instalando Java SE.**

## Java EE (Enterprise Edition)

**Java EE era una extensión de Java SE** para aplicaciones empresariales grandes.

Añadía APIs para:

- Aplicaciones web
- Persistencia en base de datos
- Transacciones
- Seguridad
- Mensajería
- Servicios distribuidos

Incluía tecnologías como:

- Servlets
- JSP
- JSF
- JPA
- EJB
- JMS
- JAX-RS (REST)
- CDI (inyección de dependencias)

Se ejecutaba en **application servers** como:

- WildFly / JBoss
- WebLogic
- WebSphere
- GlassFish

📌 **Última versión:** Java EE 8 (2017)

## Jakarta EE (actual)

En 2017–2019, Oracle transfirió Java EE a la **Eclipse Foundation**.
Desde entonces se llama **Jakarta EE**.

### ¿Qué es Jakarta EE?

Es la **continuación moderna de Java EE**, como estándar abierto.

### Cambios importantes:

### Cambio de nombre de paquetes

El cambio técnico más importante:

```java
// Antes (Java EE)
import javax.persistence.Entity;

// Ahora (Jakarta EE)
import jakarta.persistence.Entity;
```

Este cambio ocurrió a partir de **Jakarta EE 9**.

---

### Gobernanza open source

- Antes: Oracle
- Ahora: Eclipse Foundation (modelo más abierto y comunitario)

---

### Jakarta EE hoy

Jakarta EE sigue siendo un **estándar**, no un framework único.

Hay múltiples implementaciones:

- Eclipse GlassFish
- WildFly
- Open Liberty
- Payara
- Apache TomEE

> 📂 [Volver al índice](./README.md)
