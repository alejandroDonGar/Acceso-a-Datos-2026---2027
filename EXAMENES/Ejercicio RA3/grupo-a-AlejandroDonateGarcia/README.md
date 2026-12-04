# Examen de Juegos JDBC · Grupo A

![Tablero, fichas y dados de un juego de mesa](img/portada-juegos.svg)

**Duración: 3 horas · Nota máxima: 10 puntos**

Completa una API REST para un catálogo de juegos de mesa. Implementa **cinco operaciones HTTP** sobre la tabla `juegos`: consultar por ID, insertar, eliminar y las dos búsquedas específicas. La plantilla incluye las rutas, las interfaces, los DTO, las clases de dominio y de persistencia, las firmas de los mappers y la configuración de SQLite. Hay **15 métodos de operaciones** repartidos entre controlador, servicio y repositorio, además de la configuración de componentes de Spring, las conversiones, los getters y la documentación que se indican en el apartado 3.

![Cinco operaciones de la API de juegos del grupo A](img/api-grupo-a.svg)

## 1. Arranca el proyecto

```bash
mvn clean spring-boot:run
```

La API se sirve en `http://localhost:8080/api/v1/juegos` y Swagger UI está en `http://localhost:8080/swagger-ui/index.html`. La aplicación usa `data/juegos.sqlite3`, que contiene diez juegos iniciales.

### Restaura los datos iniciales

`data/juegos-backup.sqlite3` es una copia de la base con los diez juegos iniciales. Detén la aplicación y ejecuta desde la carpeta que contiene `pom.xml`:

```bash
cp data/juegos-backup.sqlite3 data/juegos.sqlite3
```

**La copia reemplaza la base activa completa.** Se perderán los cambios hechos en ella desde el inicio del ejercicio. Vuelve a arrancar la aplicación después de copiar el fichero.

También puedes reconstruir la tabla con el script SQL si tienes instalado el cliente de línea de comandos de SQLite:

```bash
sqlite3 data/juegos.sqlite3 < data/juegos-inicial.sql
```

El script elimina la tabla `juegos` si existe y la vuelve a crear con los diez juegos iniciales dentro de una transacción.

## 2. Contrato HTTP

Todas las rutas de la tabla son relativas a `/api/v1/juegos`. El `id` de la URL debe ser un entero positivo. Las respuestas de éxito con datos usan JSON. En los errores se comprueba el código HTTP.

| Operación | Resultado esperado |
|---|---|
| `GET /{id}` | `200` con el juego solicitado. `400` si el ID es inválido. `404` si el juego no existe. |
| `POST` | `201` con el juego guardado y su ID generado. `400` si el cuerpo es inválido. |
| `DELETE /{id}` | `204` sin cuerpo. `400` si el ID es inválido. `404` si el juego no existe. |
| `GET /busquedas/categoria-y-duracion` | `200` con los juegos que cumplen los filtros en el orden indicado, o `[]` si no hay coincidencias. `400` si falta un filtro o es inválido. |
| `GET /busquedas/mas-largo-para-grupo` | `200` con el juego seleccionado. `400` si falta un filtro o es inválido. `404` si no hay coincidencias. |

### Inserta un juego

Envía el `POST` a `/api/v1/juegos` con `Content-Type: application/json`. El cuerpo `JuegoRequest` requiere los seis campos siguientes. SQLite asigna el ID y la respuesta `JuegoResponse` lo incluye junto a los seis campos guardados.

| Campo JSON | Valores válidos |
|---|---|
| `nombre` | Cadena de hasta 120 caracteres, con al menos un carácter distinto de un espacio en blanco. |
| `categoria` | Cadena de hasta 60 caracteres, con al menos un carácter distinto de un espacio en blanco. |
| `precioCentimos` | Entero de 0 a 1 000 000. |
| `minJugadores` | Entero de 1 a 20. |
| `maxJugadores` | Entero de 1 a 20 y mayor o igual que `minJugadores`. |
| `duracionMinutos` | Entero de 1 a 600. |

```json
{
  "nombre": "Misión Lunar revisada",
  "categoria": "Cooperativo",
  "precioCentimos": 2950,
  "minJugadores": 1,
  "maxJugadores": 4,
  "duracionMinutos": 50
}
```

### Búsqueda múltiple

`GET /busquedas/categoria-y-duracion`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `categoria` | Cadena de hasta 60 caracteres, con al menos un carácter distinto de un espacio en blanco. |
| `maxMinutos` | Entero de 1 a 600. |

Devuelve los juegos de la **categoría exacta** cuyo tiempo de partida sea menor o igual que el máximo indicado. Ordena por tiempo de partida ascendente y, en caso de empate, por ID ascendente.

### Búsqueda individual

`GET /busquedas/mas-largo-para-grupo`

| Parámetro obligatorio | Valores válidos |
|---|---|
| `jugadores` | Entero de 1 a 20. |
| `presupuestoCentimos` | Entero de 0 a 1 000 000. |

Un juego admite al grupo si `minJugadores <= jugadores <= maxJugadores`. Entre los juegos cuyo precio no supera el presupuesto, elige el de mayor duración. Si hay empate, elige el de menor ID.

## 3. Implementación y documentación

Dentro de `ies.puesto.juegos`, el paquete `api` contiene los DTO, `model` contiene el modelo de dominio y `entity` contiene la entidad de persistencia.

- **Componentes e inyección en Spring.** Registra `JuegoService` con `@Service` y `JuegoJdbcRepository` con `@Repository`. En el controlador, recibe `IJuegoService` por constructor. En el servicio, recibe `IJuegoRepository` por constructor. Si usas `JdbcTemplate`, recíbelo por constructor en el repositorio.
- **Controlador.** Completa los cinco métodos de `JuegoJdbcController`. Usa Spring MVC para gestionar las entradas y las respuestas HTTP. Aplica la validación del cuerpo del `POST` con Bean Validation y comprueba también que el máximo de jugadores sea mayor o igual que el mínimo. Valida el ID y los filtros según el contrato. Delega las operaciones en `IJuegoService`.
- **Servicio.** Completa los cinco métodos de `JuegoService` según `IJuegoService`. Delega en `IJuegoRepository`. En el alta, utiliza el ID devuelto por el repositorio para construir el juego de dominio.
- **Repositorio.** Completa los cinco métodos de `JuegoJdbcRepository` según `IJuegoRepository`. Accede a la tabla `juegos` de SQLite mediante JDBC. Puedes usar `JdbcTemplate` o JDBC directo. Puedes implementar el filtrado, la ordenación y la selección en SQL o en Java. Las escrituras deben afectar a SQLite.
- **Conversión entre capas.** Implementa cinco conversiones: las dos de `JuegoApiMapper` y las de `JuegoDominioMapper`, `JuegoEntityMapper` y `JuegoRowMapper`. Añade los siete getters que necesitan los mappers en `Juego` y los siete en `JuegoEntity`.
- **Contratos de retorno.** La consulta por ID y la búsqueda individual usan `Optional<Juego>` en servicio y repositorio. La búsqueda múltiple usa `List<Juego>`. El repositorio devuelve el ID generado al insertar y el servicio devuelve el juego completo. El borrado devuelve `true` si se eliminó un juego.
- **Swagger/OpenAPI.** Documenta las cinco rutas y sus métodos HTTP, con descripción, entradas y códigos de respuesta. Indica qué cuerpo se devuelve en las respuestas de éxito o si se devuelve una respuesta sin cuerpo. En los errores, indica el código y cuándo se aplica.
- **Javadoc.** Documenta la responsabilidad de `IJuegoService` e `IJuegoRepository` y el contrato de sus cinco métodos. Usa `@param` y `@return` para explicar las entradas y la salida, incluido cuándo un `Optional` o una lista quedan vacíos, o qué significa el resultado del borrado.

## 4. Casos de comprobación

Ejecuta primero las búsquedas sobre los datos iniciales. Para comprobar el alta, usa el ID que devuelve la respuesta. Puedes borrar el juego recién añadido como comprobación manual.

| Petición relativa | Resultado esperado |
|---|---|
| `GET /3` | `200` con **Misión Lunar** si los datos son los iniciales. |
| `POST` con el cuerpo del ejemplo | `201` con el juego y un ID generado. `GET /{id}` devuelve el mismo juego. |
| `DELETE /{id}` con el ID del juego creado | `204` sin cuerpo. Al consultar o intentar borrarlo de nuevo, `404`. |
| `GET /0` | `400`. |
| `POST` con `minJugadores` mayor que `maxJugadores` | `400`. |
| `GET /busquedas/categoria-y-duracion?categoria=Estrategia&maxMinutos=75` | `200` con los IDs **2, 8, 10, 1**, en ese orden. |
| `GET /busquedas/mas-largo-para-grupo?jugadores=5&presupuestoCentimos=2900` | `200` con el ID **2**. Empata en duración con el juego 10. |
| `GET /busquedas/mas-largo-para-grupo?jugadores=5&presupuestoCentimos=1500` | `200` con el ID **9**. El juego 6 es más corto. |
| `GET /busquedas/categoria-y-duracion?categoria=Infantil&maxMinutos=60` | `200` con `[]`. |
| `GET /busquedas/mas-largo-para-grupo?jugadores=5&presupuestoCentimos=1499` | `404`. |
| `GET /busquedas/categoria-y-duracion?categoria=Estrategia&maxMinutos=0` | `400`. |

## 5. Rúbrica sobre 10

### Funcionamiento · 8,50 puntos

| Criterio | Comprobaciones y puntuación | Máximo |
|---|---|---:|
| Consulta por ID | `200` (0,25) y juego solicitado con todos sus campos (0,75). | **1,00** |
| Inserción | `201` (0,50), juego devuelto con sus datos e ID generado (0,50) y registro guardado en SQLite con ese ID (1,00). | **2,00** |
| Eliminación | `204` sin cuerpo (0,50) y registro indicado eliminado de SQLite (0,50). | **1,00** |
| Búsqueda múltiple | Categoría exacta y límite inclusivo (0,75), orden por tiempo de partida ascendente (0,50) y desempate por menor ID (0,25). | **1,50** |
| Búsqueda individual | Filtro de tamaño del grupo y presupuesto (0,75), selección por mayor duración (0,75) y desempate por menor ID (0,50). | **2,00** |
| Validación y casos sin resultado | `400` para entradas inválidas (0,10 por ruta, hasta 0,50). `404` en la consulta, el borrado y la búsqueda individual sin resultado, y `200` con lista vacía en la búsqueda múltiple (0,125 cada caso, hasta 0,50). | **1,00** |
| **Total** | | **8,50** |

### Documentación · 1,50 puntos

La documentación se puntúa **por separado en cada ruta que supere su caso funcional principal**. En el alta y el borrado, ese caso incluye el cambio en SQLite. En las búsquedas, incluye filtros, orden o selección y desempate. Los casos de error se evalúan en el criterio funcional de validación y ausencia.

| Comprobación por ruta | Puntos |
|---|---:|
| Swagger/OpenAPI con descripción, entradas y respuestas según el contrato | 0,10 |
| Javadoc del método correspondiente en `IJuegoService` | 0,10 |
| Javadoc del método correspondiente en `IJuegoRepository` | 0,10 |
| **Máximo por ruta** | **0,30** |
| **Máximo en las cinco rutas** | **1,50** |

Una ruta que funciona y tiene Swagger y el Javadoc de una sola interfaz suma **0,20** de documentación. Si falla en su caso principal, suma **0** de documentación y conserva el crédito funcional parcial que haya obtenido.

## 6. Entrega

Entrega el proyecto Maven con el código fuente, la configuración, los datos iniciales y el README. El profesorado ejecutará las pruebas de integración. Puedes hacer tus comprobaciones desde Swagger UI.
