package aula.juegos.mapper;

import aula.juegos.dto.ResenaRequest;
import aula.juegos.dto.ResenaResponse;
import aula.juegos.modelo.Resena;
import java.util.List;

/** Traduce entre los DTO de reseñas y el modelo de dominio. Sigue el mismo modelo que JuegoMapper. */
public final class ResenaMapper {

    private ResenaMapper() {
    }

    /** ResenaRequest → Resena nueva (sin id) del juego indicado. */
    public static Resena aDominio(long juegoId, ResenaRequest peticion) {
        String comentario = peticion.comentario() == null ? "" : peticion.comentario().strip();
        return new Resena(null, juegoId, peticion.autor().strip(), peticion.puntuacion(), comentario);
    }

    /** Resena → ResenaResponse. */
    public static ResenaResponse aRespuesta(Resena resena) {
        return new ResenaResponse(resena.getId(), resena.getJuegoId(), resena.getAutor(),
                resena.getPuntuacion(), resena.getComentario());
    }

    public static List<ResenaResponse> aRespuestas(List<Resena> resenas) {
        return resenas.stream().map(ResenaMapper::aRespuesta).toList();
    }
}
