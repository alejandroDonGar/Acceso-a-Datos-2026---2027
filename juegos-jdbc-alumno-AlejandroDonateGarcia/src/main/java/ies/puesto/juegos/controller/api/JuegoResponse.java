package ies.puesto.juegos.controller.api;

/**
 * Record JuegoResponse.
 * Lo que la API devuelve de un juego.
 *
 * @author AlejandroDonGar
 */
public record JuegoResponse(
        long id,
        String nombre,
        String categoria,
        int precioCentimos,
        int minJugadores,
        int maxJugadores,
        int duracionMinutos) {
}
