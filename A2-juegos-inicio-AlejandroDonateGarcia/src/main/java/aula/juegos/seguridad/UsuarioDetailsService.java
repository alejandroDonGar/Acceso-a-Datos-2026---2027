package aula.juegos.seguridad;

import aula.juegos.modelo.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/** Spring Security le pide el usuario por su nombre y compara la clave recibida con el hash guardado. */
@Service
public class UsuarioDetailsService implements UserDetailsService {
    private final UsuarioRepository usuarios;

    public UsuarioDetailsService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public UserDetails loadUserByUsername(String nombre) {
        // TODO 4: Busca el usuario (si no existe, UsernameNotFoundException) y devuélvelo con User.withUsername(…).password(hash).roles(rol).build().
        throw new UnsupportedOperationException("TODO 4 sin hacer");
    }
}
