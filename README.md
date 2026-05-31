# ESPE-Tech Hardware Analytics

Solución desarrollada en **Spring Boot 3.4+** para gestionar y analizar
el inventario de equipos tecnológicos institucionales, implementando
y comparando dos formas de resolver el mismo problema algorítmico.

## Estructura del Proyecto
- **`persistence`**: Entidad `HardwareEntity` y repositorio JPA.
- **`service`**: Lógica de negocio con dos implementaciones del algoritmo.
- **`controller`**: Endpoints REST que exponen los resultados.
- **`dto`**: Clase `CategoriaReporteDTO` para respuestas limpias.

## Cómo ejecutar
1. Crear base de datos `hardware_db` en PostgreSQL
2. Configurar credenciales en `application.properties`
3. Ejecutar `EspeTechApplication.java`
4. Al iniciar, se generan automáticamente 10,000 registros

## URLs disponibles
- `GET http://localhost:8080/api/inventario/reporte-imperativo`
- `GET http://localhost:8080/api/inventario/reporte-funcional`

---

## Comparativa: Imperativo vs Funcional

### Código y complejidad
El enfoque imperativo necesita declarar variables intermedias,
recorrer listas con `for` y actualizar acumuladores manualmente
en cada iteración. El resultado es más líneas y más puntos donde
puede ocurrir un error.

Con Streams, la misma lógica se expresa como una secuencia de
operaciones encadenadas: `filter` → `groupingBy` → `map`.
No hay variables que cambien de estado, todo fluye en una sola
expresión.

### Claridad al leer el código
Leyendo el código imperativo tienes que seguir el estado de varias
variables para entender qué hace. En cambio, el código funcional
dice explícitamente qué resultado quieres obtener, no cómo lograrlo.

### Cambios y mantenimiento
Si necesito cambiar el filtro (por ejemplo, de 5 años a 3 años),
en el imperativo debo encontrar la línea correcta dentro de un
bloque `if` anidado. En el funcional cambio un solo valor dentro
del `.filter()`. Menos riesgo, menos tiempo.

### Velocidad procesando 10,000 registros
| Enfoque | Tiempo aproximado |
|---------|------------------|
| Imperativo | ~40 ms |
| Funcional | ~11 ms |

El paradigma funcional resultó ser aproximadamente 4 veces más
rápido porque la API de Streams de Java está optimizada internamente
para recorrer colecciones en memoria.

## Conclusión personal
Ambos enfoques producen el mismo resultado, pero el funcional
requiere menos código, es más fácil de leer y modificar,
y además es más eficiente. El imperativo sigue siendo útil
cuando la lógica es muy específica o cuando el equipo no está
familiarizado con Streams.

## Tecnologías
- Java 21 | Spring Boot 4.0.6 | PostgreSQL | Hibernate 7

## Autor
Carlos Meneses