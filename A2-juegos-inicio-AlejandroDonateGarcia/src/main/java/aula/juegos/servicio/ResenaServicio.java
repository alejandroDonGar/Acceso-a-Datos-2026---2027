package aula.juegos.servicio;

import aula.juegos.error.RecursoNoEncontradoException;
import aula.juegos.modelo.Resena;
import aula.juegos.persistencia.IJuegoRepository;
import aula.juegos.persistencia.IResenaRepository;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/** Reglas de las reseñas: solo se puede reseñar un juego que existe. */
@Service
@Profile("jpa")
public class ResenaServicio {
    private final IJuegoRepository juegos;
    private final IResenaRepository resenas;

    public ResenaServicio(IJuegoRepository juegos, IResenaRepository resenas) {
        this.juegos = juegos;
        this.resenas = resenas;
    }

    public List<Resena> listar(long juegoId) {
        exigirJuego(juegoId);
        return resenas.findByJuego(juegoId);
    }

    public Resena buscar(long juegoId, long resenaId) {
        return resenas.findById(juegoId, resenaId).orElseThrow(() ->
                new RecursoNoEncontradoException("El juego " + juegoId + " no tiene ninguna reseña con id " + resenaId + "."));
    }

    public Resena escribir(Resena nueva) {
        exigirJuego(nueva.getJuegoId());
        return resenas.create(nueva);
    }

    private void exigirJuego(long juegoId) {
        if (juegos.findById(juegoId).isEmpty()) {
            throw new RecursoNoEncontradoException("No existe ningún juego con id " + juegoId + ".");
        }
    }
}
