package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;

/**
 * Clase JuegoDominioMapper.
 * Pasa los datos pedidos a un juego nuevo o a uno ya existente.
 *
 * @author AlejandroDonGar
 */
public final class JuegoDominioMapper {
    private JuegoDominioMapper() {}

    public static NuevoJuego aNuevoJuego(DatosJuego datos) {
        return new NuevoJuego(datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(),
                datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
    }

    // en la edición el id viene de la URL
    public static Juego aJuego(long id, DatosJuego datos) {
        return new Juego(id, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(),
                datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
    }
}
