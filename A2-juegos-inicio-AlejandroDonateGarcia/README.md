# Plataforma de juegos: un servicio REST, seis almacenamientos

Lección 09 de la ruta Spring de CodeLearn Academy. La API `/api/juegos` es siempre la misma.
Lo único que cambia es **dónde** se guardan los juegos, y eso lo decide el **perfil** activo.

| Perfil | Dónde se guardan los juegos | Clase que lo hace |
|---|---|---|
| `memoria` | En memoria (se pierden al reiniciar). Es el perfil por defecto | `JuegoMemoriaRepository` |
| `csv` | `data/juegos.csv` con Apache Commons CSV | `JuegoCsvRepository` |
| `json` | `data/juegos.json` con Jackson | `JuegoJsonRepository` |
| `xml` | `data/juegos.xml` con Jackson XML | `JuegoXmlRepository` |
| `jdbc` | Tabla `juegos_jdbc` de `data/juegos.sqlite3`, con SQL a mano | `JuegoJdbcRepository` |
| `jpa` | Tablas `desarrolladoras`, `juegos` y `resenas` de `data/juegos.sqlite3` | `JuegoJpaRepository` |

## 1. Arrancar

Necesitas JDK 21 y Maven. Desde esta carpeta (la que tiene `pom.xml`):

```sh
mvn spring-boot:run                                        # perfil memoria
mvn spring-boot:run -Dspring-boot.run.profiles=csv         # o json, xml, jdbc, jpa
```

Swagger UI: http://localhost:8080/swagger-ui/index.html

## 2. Probar la API sin escribir comandos largos

En otra terminal, desde esta carpeta:

```sh
./peticiones.sh        # Linux o macOS: muestra la lista de peticiones
./peticiones.sh 3      # ejecuta la petición 3 (crear un juego)
```

```powershell
.\peticiones.ps1      # Windows (PowerShell)
.\peticiones.ps1 3
```

Los cuerpos JSON están en la carpeta `peticiones/`. Ábrelos para ver qué se envía.

## 3. Comprobar tu trabajo

```sh
mvn test -Dtest=ComprobarMemoria   # 09.1: funciona desde el principio
mvn test -Dtest=ComprobarMappers   # 09.1.3: mappers (no arranca Spring)
mvn test -Dtest=ComprobarCsv       # 09.2.2
mvn test -Dtest=ComprobarJson      # 09.2.3 y 09.2.4
mvn test -Dtest=ComprobarXml       # 09.2.3 y 09.2.4
mvn test -Dtest=ComprobarJdbc      # 09.3
mvn test -Dtest=ComprobarJpa       # 09.4
mvn test                           # todos
```

Comprobadores: memoria, CSV, JSON, XML y JDBC tienen 11 comprobaciones cada uno; JPA, 16; mappers, 5.
Cada comprobación imprime `[ OK ]` o `[FALLO]` con una pista, y al final `PRUEBAS SUPERADAS: n / N`.

## 4. Dónde está cada cosa

```
controlador/   HTTP: recibe y devuelve DTO
dto/           JuegoRequest, JuegoResponse (records)
mapper/        JuegoMapper: DTO ↔ Juego (métodos static)
servicio/      JuegoServicio: reglas, solo conoce IJuegoRepository
modelo/        Juego: el modelo de dominio
persistencia/  IRepository, IJuegoRepository y una carpeta por almacenamiento,
               cada una con su mapper static (CSV, archivo, fila JDBC, entidad JPA)
```

## 5. Si algo falla

- **El puerto 8080 está ocupado:** cierra la otra aplicación o arranca con `-Dspring-boot.run.arguments=--server.port=8081`.
- **`UnsupportedOperationException: TODO n sin hacer`:** ese hueco está por completar. Busca `TODO n` en el proyecto.
- **Con `jdbc` o `jpa` no aparece la base de datos:** se crea en `data/juegos.sqlite3` al arrancar con ese perfil.

## Ampliación A1 · Pruebas

```sh
mvn test -Dtest='JuegoServicioTest,JuegoControllerWebTest,JuegoJpaRepositoryTest,ApiIntegracionTest'
```

Las pruebas están en `src/test/java/aula/juegos/pruebas`. Los TODO 1 a 6 son pruebas a medio escribir: cada una falla con «TODO n sin hacer» hasta que la completas.

## Ampliación A2 · Seguridad

Leer es libre; crear y cambiar pide usuario; borrar, el rol ADMIN. Usuarios de clase: `ana` / `ana123` (JUGADOR) y `admin` / `admin123` (ADMIN).

```sh
curl -i -u ana:ana123 -X POST http://localhost:8080/api/juegos -H "Content-Type: application/json" -d @peticiones/juego-nuevo.json
mvn test -Dtest=ComprobarSeguridad
```

Si el comprobador no llega a arrancar, lee el primer error: suele ser el TODO 1 (falta el `PasswordEncoder`).
