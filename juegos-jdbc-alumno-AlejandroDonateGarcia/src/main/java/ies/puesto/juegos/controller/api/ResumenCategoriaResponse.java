package ies.puesto.juegos.controller.api;

/**
 * Record ResumenCategoriaResponse.
 * Cuántos juegos hay de una categoría.
 *
 * @author AlejandroDonGar
 */
public record ResumenCategoriaResponse(
        String categoria,
        long cantidad) {
}
