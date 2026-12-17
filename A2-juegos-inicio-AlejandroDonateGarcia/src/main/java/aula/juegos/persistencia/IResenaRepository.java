package aula.juegos.persistencia;

import aula.juegos.modelo.Resena;
import java.util.List;
import java.util.Optional;

/** Reseñas de un juego. Solo tiene implementación JPA, porque necesita tablas relacionadas. */
public interface IResenaRepository {

    List<Resena> findByJuego(long juegoId);

    Optional<Resena> findById(long juegoId, long resenaId);

    Resena create(Resena resena);
}
