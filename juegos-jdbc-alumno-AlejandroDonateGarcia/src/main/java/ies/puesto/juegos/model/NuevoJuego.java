package ies.puesto.juegos.model;

/**
 * Record NuevoJuego.
 * Un juego que aún no se ha guardado (todavía no tiene ID).
 *
 * @author AlejandroDonGar
 */
public record NuevoJuego(
        String titulo,
        String genero,
        int costeEnCentimos,
        int jugadoresMinimos,
        int jugadoresMaximos,
        int minutosDePartida) {
}
