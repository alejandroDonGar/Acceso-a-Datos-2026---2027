package ies.puesto.juegos.model;

/**
 * Record ResumenCategoria.
 * Una categoría y cuántos juegos tiene.
 *
 * @author AlejandroDonGar
 */
public record ResumenCategoria(
        String genero,
        long totalJuegos) {
}
