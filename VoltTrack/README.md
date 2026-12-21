# VoltTrack ⚡

**Proyecto de 2.º DAW: aplicación web MVC con Spring Boot + Thymeleaf.**

VoltTrack permite guardar recargas de vehículos eléctricos, distinguir entre recarga doméstica y pública, calcular su coste, consultar un resumen, ver una gráfica semanal y buscar/ordenar/eliminar los registros. Incluye un formulario interactivo con cálculo en tiempo real y un apodo guardado en una cookie.

## Cómo arrancar el proyecto

**Requisitos:** Java 17 o posterior y Maven 3.6.3 o superior (o un IDE que integre Maven, como IntelliJ/Eclipse/ST​S).

1. Descomprime el ZIP y abre la carpeta `VoltTrack` en IntelliJ o Eclipse como **proyecto Maven**.
2. Espera a que Maven descargue las dependencias de `pom.xml`.
3. Ejecuta la clase `src/main/java/com/daw/volttrack/VoltTrackApplication.java`.
4. Abre en tu navegador **http://localhost:8080**.

También puedes iniciarlo desde un terminal dentro de la carpeta:

```bash
mvn spring-boot:run
```

Para ejecutar los tests:

```bash
mvn test
```

> La primera vez se muestran **siete recargas de ejemplo** para que la aplicación no esté vacía. Pulsa **Vaciar datos** para empezar desde cero.

## Qué hace la aplicación

- Registrar recargas: fecha, lugar, energía, precio y tipo; en las públicas, opcionalmente una tarifa fija.
- Calcular automáticamente el coste. Casa: `kWh × precio`. Pública: `kWh × precio + tarifa de conexión`.
- Mostrar estadísticas totales: número de recargas, kWh, gasto y coste medio.
- Representar los últimos 7 días con una matriz `double[7][2]` y barras de dos colores.
- Buscar por lugar o tipo y ordenar por fecha, coste o energía.
- Eliminar recargas individuales o vaciar todo el historial.
- Guardar el historial y el contador de acciones en **HttpSession**.
- Guardar un apodo durante 30 días en una **cookie**.
- Validar campos con excepciones, incluidos números decimales escritos con coma.

## Dónde están los requisitos

| Requisito | Archivo / ejemplo |
|---|---|
| Funciones / métodos | `RecargaService.java`: `crear`, `calcularResumen`, `obtenerSemana` |
| Clase String | `RecargaService.java`: `trim`, `length`, `substring`, `toLowerCase`, `contains`, `replace` |
| Excepciones | `RecargaService.java`: `try/catch`, `NumberFormatException`, `IllegalArgumentException` |
| Matrices | `RecargaService.java`: `double[][] matriz = new double[7][2]` |
| POO y objetos | `Recarga`, `RecargaCasa`, `RecargaPublica` |
| Herencia y polimorfismo | `extends Recarga` y `calcularCoste()` sobrescrito |
| Ordenación | `RecargaService.java`: `Comparator`, `sort` |
| Estructuras dinámicas | `List<Recarga>`, `ArrayList<Recarga>` |
| Interfaces | `Calculable.java` e `implements Calculable` |
| Sessions | `VoltTrackController.java`: `HttpSession` |
| Cookies | `VoltTrackController.java`: `@CookieValue`, `ResponseCookie` |
| Thymeleaf | `templates/inicio.html`: `th:each`, `th:text`, `th:if`, etc. |
| MVC | modelos, servicio y controlador; plantilla como vista |
| Interactividad extra | formulario, búsqueda, eliminación, CSS y `static/js/app.js` |

## Estructura

```text
VoltTrack/
├── pom.xml
├── src/main/java/com/daw/volttrack/
│   ├── VoltTrackApplication.java
│   ├── controller/VoltTrackController.java
│   ├── model/Calculable.java, Recarga.java, RecargaCasa.java,
│   │         RecargaPublica.java, Resumen.java, FilaSemana.java
│   └── service/RecargaService.java
├── src/main/resources/
│   ├── templates/inicio.html
│   ├── static/css/estilos.css
│   ├── static/js/app.js
│   └── application.properties
├── src/test/java/com/daw/volttrack/service/RecargaServiceTest.java
└── docs/
    ├── DOCUMENTACION.md
    └── GUION_PRESENTACION.md
```

## Nota importante

Es un proyecto de clase **sin base de datos**. Las recargas solo permanecen en la sesión del navegador y se perderán si esta caduca o se reinicia el servidor. No es una aplicación de producción ni almacena datos de otros usuarios.

**Tecnologías:** Java 17, Spring Boot 3.5.16, Spring MVC, Thymeleaf, HTML5, CSS3 y JavaScript.
