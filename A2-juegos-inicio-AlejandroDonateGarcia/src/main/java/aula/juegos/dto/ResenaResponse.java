package aula.juegos.dto;

/** Datos que la API devuelve de una reseña. */
public record ResenaResponse(long id, long juegoId, String autor, int puntuacion, String comentario) {
}
