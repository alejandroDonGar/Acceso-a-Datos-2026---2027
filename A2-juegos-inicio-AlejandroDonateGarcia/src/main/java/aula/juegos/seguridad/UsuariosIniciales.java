package aula.juegos.seguridad;

import aula.juegos.modelo.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Al arrancar, crea la tabla y los dos usuarios de PIXEL PLAY con las claves de la configuración. */
@Component
public class UsuariosIniciales implements CommandLineRunner {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder codificador;
    private final String adminClave;
    private final String jugadorClave;

    public UsuariosIniciales(UsuarioRepository usuarios, PasswordEncoder codificador,
                             @Value("${pixelplay.usuarios.admin-clave}") String adminClave,
                             @Value("${pixelplay.usuarios.jugador-clave}") String jugadorClave) {
        this.usuarios = usuarios;
        this.codificador = codificador;
        this.adminClave = adminClave;
        this.jugadorClave = jugadorClave;
    }

    @Override
    public void run(String... args) {
        usuarios.crearTablaSiNoExiste();
        guardar("admin", adminClave, "ADMIN");
        guardar("ana", jugadorClave, "JUGADOR");
    }

    private void guardar(String nombre, String clave, String rol) {
        // TODO 5: Guarda el usuario con el hash de la clave: codificador.encode(clave). Nunca guardes la clave tal cual.
        throw new UnsupportedOperationException("TODO 5 sin hacer");
    }
}
