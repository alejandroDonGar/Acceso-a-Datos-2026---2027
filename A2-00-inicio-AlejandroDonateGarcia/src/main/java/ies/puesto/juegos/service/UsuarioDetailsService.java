package ies.puesto.juegos.service;
import ies.puesto.juegos.model.Usuario;
import ies.puesto.juegos.repository.InMemoryUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private InMemoryUsuarioRepository usuariosRepository;

    @Autowired
    public void setUsuarioRepository(InMemoryUsuarioRepository usuariosRepository) {
        this.usuariosRepository = this.usuariosRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String nombre) {
        Usuario usuario = usuariosRepository.buscar(nombre)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return User.withUsername(usuario.nombre()).password(usuario.claveHash()).roles(usuario.rol()).build();
    }
}

