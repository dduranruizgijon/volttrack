# GUION PARA EXPLICAR VOLTTRACK (6 MINUTOS 30 SEGUNDOS)

> Preparado para una explicación de **menos de 7 minutos**. No es obligatorio leerlo palabra por palabra; sigue los tiempos y enseña cada pantalla.

## 0:00 - 0:40 | Presentación

«Mi proyecto se llama **VoltTrack**. Es una aplicación web para controlar las recargas de un coche eléctrico. He elegido este tema porque permite calcular el gasto real de cargar en casa y en cargadores públicos. La he hecho con Java, Spring Boot, Thymeleaf, HTML, CSS y un poco de JavaScript. Su objetivo es registrar recargas, ver estadísticas y analizar el consumo de la última semana».

**Mostrar:** pantalla principal.

## 0:40 - 1:45 | Funciones e interactividad

«Arriba aparecen cuatro estadísticas: kWh totales, coste acumulado, número de recargas y coste medio. Aquí puedo añadir una recarga. Selecciono si es doméstica o pública, pongo la fecha, los kWh, el precio y el lugar. La pública permite añadir una tarifa fija. Mientras escribo, JavaScript me muestra una estimación, pero el cálculo definitivo lo hace Java».

**Demostración:** escoger “Punto público”, poner 40 kWh, 0,40 €/kWh, 0,50 € de conexión y lugar “Cargador de prueba”. Mostrar que sale **16,50 €** y registrar.

## 1:45 - 2:40 | POO, herencia e interfaz

«El modelo tiene una clase abstracta llamada `Recarga` con los atributos comunes. Después hay dos clases hijas: `RecargaCasa` y `RecargaPublica`, que heredan de ella. Además, utilizo la interfaz `Calculable`, con el método `calcularCoste`. Cada clase calcula de forma diferente: en casa multiplica energía por precio y en pública suma también la tarifa de conexión. Esto es un ejemplo de herencia y polimorfismo».

**Mostrar:** `Calculable.java`, `Recarga.java` y el método `calcularCoste()` en las dos clases hijas.

## 2:40 - 3:35 | ArrayList, String y excepciones

«Para guardar las recargas uso un `ArrayList`, que es una estructura dinámica porque permite añadir y eliminar elementos. En el servicio también uso métodos de `String` como `trim`, `length`, `replace` o `contains` para limpiar textos y hacer búsquedas. Con `try/catch` controlo errores: si escribo un número que no es válido, la aplicación no se rompe, sino que me muestra un mensaje».

**Demostración:** escribir `abc` en kWh e intentar registrar; enseñar el aviso de error.

## 3:35 - 4:25 | Matriz y métodos de ordenación

«Esta gráfica utiliza una matriz `double[7][2]`: siete filas para los últimos siete días y dos columnas para las recargas domésticas y públicas. Recorro las recargas, las sumo en su posición y Thymeleaf pinta las barras. También puedo buscar en el historial y ordenar con `Comparator`, por ejemplo por mayor coste o mayor cantidad de energía».

**Demostración:** mostrar las barras, el desplegable de ordenación y un filtro de búsqueda.

## 4:25 - 5:30 | MVC y Thymeleaf

«He organizado el código siguiendo el patrón MVC. Las clases `Recarga` son el modelo, `VoltTrackController` recibe las peticiones y la vista es `inicio.html`. El controlador llama a `RecargaService`, que tiene los cálculos y validaciones. Después envía los datos al HTML usando Thymeleaf. Por ejemplo, `th:each` recorre los registros para montar la tabla y `th:text` muestra cada valor».

**Mostrar:** `VoltTrackController.java` (GET y POST), y `inicio.html` (buscar `th:each`).

## 5:30 - 6:15 | Sesiones y cookies

«Con `HttpSession` guardo el historial de las recargas y un contador de acciones durante la sesión actual. Para las cookies he añadido una personalización: si escribo mi apodo y lo guardo, la web me saluda con ese nombre en futuras visitas del navegador durante 30 días. La cookie solo guarda el apodo».

**Demostración:** cambiar el apodo, guardar y recargar la página.

## 6:15 - 6:30 | Cierre

«En resumen, VoltTrack integra todos los conceptos exigidos, desde POO, interfaces y matrices hasta MVC, Thymeleaf, sesiones y cookies. Además, he intentado que sea una aplicación útil, sencilla y visual. Gracias».

---

## Preparación antes de grabar o exponer

- Tener `http://localhost:8080` abierto y el proyecto cargado en IntelliJ/Eclipse.
- No perder tiempo buscando archivos: dejar abiertas las clases `Calculable`, `RecargaService`, `VoltTrackController` e `inicio.html`.
- Dejar visibles las recargas de ejemplo al inicio para enseñar la matriz.
- Ensayar la demo: en 6:30 hay 30 segundos de margen hasta el límite de 7 minutos.
