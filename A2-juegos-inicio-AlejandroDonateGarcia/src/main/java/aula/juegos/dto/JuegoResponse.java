package aula.juegos.dto;

import java.math.BigDecimal;

/** Datos que la API devuelve de un juego (Java → JSON). */
public record JuegoResponse(long id, String titulo, String genero, BigDecimal precio, String desarrolladora) {
}
