# ESPE-Tech Hardware Analytics

Solución desarrollada en **Spring Boot 4.0.6** para gestionar y analizar el inventario de equipos tecnológicos institucionales, implementando y comparando dos formas de resolver el mismo problema algorítmico.

El sistema procesa registros de hardware, filtra los equipos activos comprados en los últimos cinco años, agrupa la información por categoría y genera reportes con total de equipos, valor acumulado, promedio de precio y equipo más caro. Además, incorpora un servicio `AiService` para construir un resumen dinámico del inventario a partir de los resultados obtenidos.

## Estructura del Proyecto

* **`persistence`**: Entidad `HardwareEntity` y repositorio JPA.
* **`service`**: Lógica de negocio con dos implementaciones del algoritmo: imperativa y funcional. También contiene `DataGeneratorService` para generar registros de prueba y `AiService` para crear el resumen dinámico del inventario.
* **`controller`**: Endpoints REST que exponen los reportes y el resumen generado.
* **`dto`**: Clase `CategoriaReporteDTO` para devolver respuestas limpias y ordenadas.

## Cómo ejecutar

1. Crear la base de datos `hardware_db` en PostgreSQL.
2. Configurar las credenciales de conexión en `application.properties`.
3. Ejecutar la clase `EspeTechApplication.java`.
4. Al iniciar la aplicación, se generan automáticamente 10,000 registros de hardware.
5. Probar los endpoints desde el navegador o desde una herramienta como Postman.

## URLs disponibles

* `GET http://localhost:8080/api/inventario/reporte-imperativo`
* `GET http://localhost:8080/api/inventario/reporte-funcional`
* `GET http://localhost:8080/api/inventario/resumen-ai`

---

## Funcionamiento del sistema

El sistema trabaja con registros de equipos tecnológicos institucionales. Cada registro contiene información como modelo, categoría, precio, fecha de compra y estado del equipo.

El procesamiento considera únicamente los equipos con estado `ACTIVO` y comprados dentro de los últimos cinco años. Luego, los datos se agrupan por categoría para calcular:

* Total de equipos por categoría.
* Valor total acumulado.
* Promedio de precio.
* Equipo más caro por categoría.

Los resultados se muestran mediante dos endpoints diferentes, uno desarrollado con programación imperativa y otro con programación funcional usando Streams.

## Resumen dinámico con AiService

Se implementó la clase `AiService` para generar un resumen automático del inventario a partir del reporte funcional. Este servicio toma los datos procesados y construye un mensaje descriptivo con el total de equipos activos, el valor acumulado del inventario, la categoría con mayor valoración económica y el equipo más caro identificado.

El resumen se puede consultar mediante el siguiente endpoint:

`GET http://localhost:8080/api/inventario/resumen-ai`

Ejemplo de respuesta:

`Resumen de Inventario: se analizaron 2585 equipos activos comprados en los últimos 5 años. El valor total acumulado del inventario es de $6680919.00. La categoría con mayor valor acumulado es Servidor, con un valor total de $2243397.00. El equipo más caro registrado en esa categoría es Acer Aspire.`

---

## Comparativa: Imperativo vs Funcional

### Código y complejidad

El paradigma imperativo necesita declarar variables intermedias, recorrer listas con estructuras `for` y actualizar acumuladores manualmente en cada iteración. Esto genera más líneas de código y más puntos donde puede aparecer un error durante el mantenimiento.

Con Streams, la misma lógica se expresa como una secuencia de operaciones encadenadas: `filter`, `groupingBy`, `map` y operaciones de reducción. La solución funcional evita modificar variables externas y presenta el procesamiento como una cadena de transformación de datos.

### Claridad al leer el código

En el código imperativo, la persona que revisa el programa debe seguir el cambio de varias variables para comprender cómo se llega al resultado. En cambio, el código funcional muestra de forma más directa qué operación se realiza sobre la colección.

El paradigma funcional resulta más legible porque organiza el algoritmo por etapas: filtrar, agrupar, calcular y transformar. Esto ayuda a entender el flujo general del procesamiento sin revisar tantos bloques internos.

### Cambios y mantenimiento

Si se requiere cambiar el filtro, por ejemplo, pasar de cinco años a tres años, en el paradigma imperativo se debe revisar el bloque de condiciones dentro del recorrido. En el paradigma funcional, el cambio se realiza directamente dentro del `.filter()`.

Por esta razón, el enfoque funcional facilita el mantenimiento cuando se trabaja con colecciones de datos y operaciones de análisis.

### Velocidad procesando 10,000 registros

| Enfoque    | Tiempo aproximado |
| ---------- | ----------------- |
| Imperativo | ~40 ms            |
| Funcional  | ~11 ms            |

En las pruebas locales, el paradigma funcional mostró un menor tiempo aproximado de procesamiento. Esto se debe a que la API de Streams de Java está optimizada para recorrer, filtrar, agrupar y transformar colecciones en memoria.

## Conclusión personal

Ambos enfoques producen el mismo resultado y cumplen con el problema algorítmico planteado. Sin embargo, el paradigma funcional requiere menos código, resulta más fácil de leer y facilita los cambios posteriores.

El paradigma imperativo sigue siendo útil cuando la lógica requiere control detallado paso a paso o cuando el equipo de desarrollo no está familiarizado con Streams. Aun así, para este caso de análisis de inventario, la solución funcional ofrece una estructura más limpia, ordenada y eficiente.

## Tecnologías utilizadas

* Java 21
* Spring Boot 4.0.6
* PostgreSQL
* Hibernate 7
* Spring Data JPA

## Autor

Carlos Meneses
