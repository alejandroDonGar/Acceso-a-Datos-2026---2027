package ies.puesto.juegos.model;

/**
 * Record DatosJuego.
 * Los datos de un juego que se quiere crear o cambiar.
 *
 * @author AlejandroDonGar
 */
public record DatosJuego(
        String nombreSolicitado,
        String categoriaSolicitada,
        int precioSolicitado,
        int minJugadoresSolicitado,
        int maxJugadoresSolicitado,
        int duracionSolicitada) {
}
