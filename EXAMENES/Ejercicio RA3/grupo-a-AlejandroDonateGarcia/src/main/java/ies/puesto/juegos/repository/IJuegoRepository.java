package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.List;
import java.util.Optional;

/**
 * Clase IJuegoRepository
 *
 * @author AlejandroDonGar
 */
public interface IJuegoRepository {
    /**
     * Busca un juego por su identificador
     *
     * @param id Identificador del juego a buscar
     * @return Devuelve un juego o un elemento vacio si no lo encuentra
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Crea un nuevo juego en la bbdd
     *
     * @param datos Datos del nuevo juego a insertar
     * @return
     */
    long insertar(DatosJuego datos);

    /**
     * Elimina un juego usando su identificador
     *
     * @param id Identificador del juego a eliminar
     * @return Devuelve 1 si se elimino o 0 si fallo
     */
    boolean eliminar(long id);

    /**
     * Busca los juegos de una categoria que duren menos de un tiempo determinado
     *
     * @param categoria Categoria de los juegos a buscar
     * @param maxMinutos Duracion maxima de los juegos
     * @return Devuelve una lista de los juegos encontrados por su categoria y duracion maxima
     */
    List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    /**
     * Busca los juegos mas largos para grupos
     *
     * @param jugadores Numero de jugadores que el juego debe tener
     * @param presupuestoCentimos Precio del juego
     * @return Devuelve un juego encontrado para x numero de personas y por un precio
     */
    Optional<Juego> buscarMasLargoParaGrupo(int jugadores, int presupuestoCentimos);
}
