# DOCUMENTACIÓN DEL PROYECTO

## 1. Título: VoltTrack - Tu energía, bajo control

**Tipo de proyecto:** aplicación web para la asignatura de 2.º de DAW.  
**Tecnologías:** Java 17, Spring Boot, Spring MVC, Thymeleaf, HTML, CSS y JavaScript.

## 2. Descripción

VoltTrack es un pequeño gestor de recargas de vehículos eléctricos. He elegido esta idea porque cada vez hay más coches eléctricos y es útil saber cuánto se gasta cargando en casa frente a cargar en la calle.

La aplicación deja añadir recargas, calcular automáticamente el coste de cada una, consultar estadísticas y ver una gráfica de los últimos siete días. También permite buscar, ordenar y borrar las recargas guardadas. El diseño se adapta al móvil y al ordenador.

## 3. ¿Qué información maneja?

Cada recarga tiene: identificador, fecha, lugar de carga, cantidad de energía (kWh), precio por kWh y tipo de recarga (doméstica o pública). Las recargas públicas pueden llevar además una tarifa fija de conexión.

Fórmulas utilizadas:
- **Carga doméstica:** coste = energía × precio/kWh.
- **Carga pública:** coste = energía × precio/kWh + tarifa fija.

El historial y el número de acciones se guardan en una **sesión** (`HttpSession`). El apodo del conductor se guarda durante 30 días con una **cookie**, por lo que se recuerda en siguientes visitas con el mismo navegador.

## 4. ¿Cómo se utiliza?

**Pantalla principal:** presenta cuatro tarjetas con los kWh totales, el gasto acumulado, el número de recargas y el coste medio. Los valores cambian cuando añadimos o borramos una recarga.

**Nueva recarga:** seleccionamos “En casa” o “Punto público”, fecha, kWh, precio por kWh y lugar. Si elegimos punto público, aparece una casilla opcional para la tarifa fija. JavaScript calcula una vista previa del precio sin necesidad de enviar el formulario. Al pulsar “Registrar recarga”, el controlador llama al servicio de Java, valida los datos y guarda el objeto en la sesión.

**Gráfica de 7 días:** muestra dos barras por día, una para casa y otra para puntos públicos. Los valores proceden de una matriz de siete filas y dos columnas. Si añadimos una recarga en una fecha reciente, se actualiza la barra correspondiente.

**Historial:** presenta una tabla con fecha, lugar, tipo, energía, precio y coste final. Se pueden buscar lugares, ordenar por más recientes, más antiguas, mayor coste o más energía, y eliminar una fila. También hay un botón para vaciar todo el historial.

**Personalización:** en la parte inferior podemos introducir un apodo. Al guardarlo, se escribe una cookie para mostrar el nombre en las siguientes visitas.

La aplicación comienza con siete recargas de ejemplo. Se pueden borrar desde el aviso superior.

## 5. Recursos obligatorios empleados

| Recurso | Dónde se utiliza y para qué |
|---|---|
| **Funciones** | Métodos `crear`, `calcularResumen`, `filtrarYOrdenar`, `obtenerSemana` en `RecargaService` |
| **String** | `trim`, `replace`, `length`, `substring`, `toUpperCase`, `toLowerCase`, `contains` para limpiar, validar y buscar textos |
| **Excepciones** | `try/catch` para fechas y decimales; se lanza `IllegalArgumentException` para mostrar errores al usuario |
| **Matrices** | `double[7][2]`, consumo de 7 días separado en casa/pública |
| **POO** | Objetos de tipo `RecargaCasa` y `RecargaPublica` creados mediante constructores |
| **Herencia** | Las dos clases hijas heredan de la clase abstracta `Recarga` |
| **Ordenación** | `Comparator` + `sort` por fecha, coste o energía |
| **Estructuras dinámicas** | `ArrayList<Recarga>` permite añadir y eliminar sin tamaño fijo |
| **Interfaces** | `Calculable`, cuyo método `calcularCoste` implementan las recargas |
| **Sesiones** | `HttpSession` almacena historial y contador de acciones |
| **Cookies** | `ResponseCookie` y `@CookieValue` para recordar el apodo |
| **Thymeleaf** | Plantilla HTML con `th:each`, `th:if`, `th:text`, `th:action`, etc. |
| **MVC** | Modelo: clases de Java. Controlador: `VoltTrackController`. Vista: `inicio.html` |

## 6. Ejemplo de uso

1. Entramos en **http://localhost:8080**.
2. Elegimos “Punto público” e introducimos 40 kWh, 0,40 €/kWh y una tarifa fija de 0,50 €.
3. La vista previa muestra **16,50 €**.
4. Guardamos la recarga y aparece en el historial. El gasto acumulado y los kWh aumentan.
5. En “Ordenar” elegimos “Mayor coste” y buscamos “pública”.
6. Eliminamos esa recarga y comprobamos que el resumen vuelve a cambiar.
7. Escribimos un apodo en el pie de página, pulsamos “Guardar cookie” y recargamos la web para ver que se mantiene.

## 7. Estructura MVC

- **Modelo:** `Recarga`, `RecargaCasa`, `RecargaPublica`, `Calculable`, `Resumen`, `FilaSemana`.
- **Controlador:** `VoltTrackController`: recibe los formularios HTTP, utiliza la sesión y decide qué plantilla mostrar.
- **Lógica de negocio:** `RecargaService`: validaciones, cálculos, filtros, ordenación y matriz semanal.
- **Vista:** `templates/inicio.html` con Thymeleaf, más los estilos CSS y el JavaScript de la vista previa.

## 8. Pruebas y limitaciones

Se incluyen cinco pruebas unitarias para validar los costes, la tarifa fija, los números incorrectos, la matriz y el ordenamiento. Además, se recomienda probar desde la interfaz: recargar con coma decimal, introducir un número inválido, buscar, eliminar y comprobar la cookie.

**Limitaciones:** por sencillez no hay cuentas ni base de datos; el contenido se pierde al expirar la sesión o reiniciar la aplicación. La gráfica solo muestra la última semana. La cookie guarda únicamente un apodo, no el historial de recargas.

## 9. Conclusión

He intentado utilizar los contenidos de Java de una forma útil, no solo añadirlos por cumplir. Con la herencia distingo los tipos de carga, con una interfaz y polimorfismo calculo el coste, con `ArrayList` gestiono las recargas y con una matriz genero la gráfica. Spring Boot se encarga de la parte web mediante MVC, Thymeleaf, sesiones y cookies.
