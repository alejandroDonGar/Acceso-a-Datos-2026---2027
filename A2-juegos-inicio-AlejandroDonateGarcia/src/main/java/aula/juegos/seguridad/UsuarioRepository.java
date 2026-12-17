package aula.juegos.seguridad;

import aula.juegos.modelo.Usuario;
import java.util.Optional;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/**
 * Los usuarios viven en la tabla usuarios de la misma base de datos, sea cual sea el perfil de juegos.
 * El SQL es estándar: funciona igual con SQLite y con PostgreSQL.
 */
@Repository
public class UsuarioRepository {
    private final JdbcClient jdbc;

    public UsuarioRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public void crearTablaSiNoExiste() {
        jdbc.sql("""
                CREATE TABLE IF NOT EXISTS usuarios (
                    nombre     VARCHAR(40)  PRIMARY KEY,
                    clave_hash VARCHAR(100) NOT NULL,
                    rol        VARCHAR(10)  NOT NULL
                )""").update();
    }

    public Optional<Usuario> buscar(String nombre) {
        return jdbc.sql("SELECT nombre, clave_hash, rol FROM usuarios WHERE nombre = ?")
                .param(nombre)
                .query((fila, n) -> new Usuario(fila.getString("nombre"), fila.getString("clave_hash"), fila.getString("rol")))
                .optional();
    }

    /** Guarda el usuario; si ya existía, lo sustituye (así la clave siempre es la de la configuración). */
    public void guardar(Usuario usuario) {
        jdbc.sql("DELETE FROM usuarios WHERE nombre = ?").param(usuario.nombre()).update();
        jdbc.sql("INSERT INTO usuarios (nombre, clave_hash, rol) VALUES (?, ?, ?)")
                .params(usuario.nombre(), usuario.claveHash(), usuario.rol())
                .update();
    }
}
