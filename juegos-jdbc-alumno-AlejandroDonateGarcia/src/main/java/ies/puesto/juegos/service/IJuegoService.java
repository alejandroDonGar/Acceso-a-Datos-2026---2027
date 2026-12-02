package ies.puesto.juegos.service;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.ResumenCategoria;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz IJuegoService.
 * Lo que se puede hacer con los juegos.
 *
 * @author AlejandroDonGar
 */
public interface IJuegoService {

    /**
     * Lista todos los juegos.
     *
     * @return lista de juegos; puede estar vacía
     */
    List<Juego> listar();

    /**
     * Busca un juego por su ID.
     *
     * @param id identificador del juego
     * @return el juego, o vacío si no existe
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Da de alta un juego.
     *
     * @param datos datos ya validados
     * @return el juego guardado con su ID
     */
    Juego crear(DatosJuego datos);

    /**
     * Cambia los datos de un juego.
     *
     * @param id    identificador de la URL
     * @param datos datos nuevos ya validados
     * @return el juego actualizado, o vacío si el ID no existe
     */
    Optional<Juego> actualizar(long id, DatosJuego datos);

    /**
     * Borra un juego.
     *
     * @param id identificador del juego
     * @return true si se borró; false si el ID no existe
     */
    boolean eliminar(long id);

    /**
     * Juegos cuyo nombre contiene el texto.
     *
     * @param texto texto a buscar
     * @return lista de juegos; vacía si no hay coincidencias
     */
    List<Juego> buscarPorNombre(String texto);

    /**
     * Juegos dentro de un rango de precio y que no pasan de una duración.
     *
     * @param desde      precio mínimo en céntimos
     * @param hasta      precio máximo en céntimos
     * @param maxMinutos duración máxima
     * @return lista de juegos; vacía si no hay coincidencias
     */
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);

    /**
     * Juegos para un grupo de ese tamaño.
     *
     * @param jugadores tamaño del grupo
     * @return lista de juegos; vacía si no hay coincidencias
     */
    List<Juego> buscarParaGrupo(int jugadores);

    /**
     * El juego más corto de una categoría.
     *
     * @param categoria categoría exacta
     * @return el juego, o vacío si la categoría no tiene juegos
     */
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);

    /**
     * Categorías con al menos ese número de juegos.
     *
     * @param minimo número mínimo de juegos
     * @return lista de categorías con su total; vacía si ninguna llega
     */
    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
