package aula.juegos.mapper;

import aula.juegos.dto.JuegoRequest;
import aula.juegos.dto.JuegoResponse;
import aula.juegos.modelo.Juego;
import java.util.List;

/**
 * Traduce entre los DTO de la API y el modelo de dominio.
 * Solo tiene métodos static: no guarda estado y no hace falta crear objetos.
 */
public final class JuegoMapper {

    private JuegoMapper() {
        // Constructor privado: nadie puede hacer new JuegoMapper()
    }

    /** JuegoRequest → Juego nuevo (todavía sin id). */
    public static Juego aDominio(JuegoRequest peticion) {
        return new Juego(null,
                peticion.titulo().strip(),
                peticion.genero().strip(),
                peticion.precio(),
                peticion.desarrolladora().strip());
    }

    /** Juego → JuegoResponse. */
    public static JuegoResponse aRespuesta(Juego juego) {
        return new JuegoResponse(
                juego.getId(),
                juego.getTitulo(),
                juego.getGenero(),
                juego.getPrecio(),
                juego.getDesarrolladora());
    }

    /** Lista de juegos → lista de respuestas, aplicando aRespuesta a cada uno. */
    public static List<JuegoResponse> aRespuestas(List<Juego> juegos) {
        return juegos.stream().map(JuegoMapper::aRespuesta).toList();
    }
}
