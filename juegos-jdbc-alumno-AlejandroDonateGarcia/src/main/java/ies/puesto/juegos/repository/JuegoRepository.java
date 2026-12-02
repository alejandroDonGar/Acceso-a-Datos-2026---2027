package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz JuegoRepository.
 * Lo que se puede guardar y buscar de los juegos.
 *
 * @author AlejandroDonGar
 */
public interface JuegoRepository {

    /**
     * Lista todos los juegos ordenados por ID.
     *
     * @return lista de juegos; vacía si no hay ninguno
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
     * Guarda un juego nuevo. El ID lo genera SQLite.
     *
     * @param juego datos del juego
     * @return el juego guardado con su ID
     */
    Juego crear(NuevoJuego juego);

    /**
     * Cambia los datos de un juego existente.
     *
     * @param juego juego con el ID a cambiar y los datos nuevos
     * @return true si se cambió; false si el ID no existe
     */
    boolean actualizar(Juego juego);

    /**
     * Borra un juego.
     *
     * @param id identificador del juego
     * @return true si se borró; false si el ID no existe
     */
    boolean eliminar(long id);

    /**
     * Juegos cuyo nombre contiene el texto, ordenados por nombre e ID.
     *
     * @param texto texto a buscar
     * @return lista de juegos; vacía si no hay coincidencias
     */
    List<Juego> buscarPorNombre(String texto);

    /**
     * Juegos con el precio entre desde y hasta (incluidos) y que no duran más de maxMinutos,
     * ordenados por precio e ID.
     *
     * @param desde      precio mínimo en céntimos
     * @param hasta      precio máximo en céntimos
     * @param maxMinutos duración máxima
     * @return lista de juegos; vacía si no hay coincidencias
     */
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);

    /**
     * Juegos a los que puede jugar un grupo de ese tamaño, ordenados por duración e ID.
     *
     * @param jugadores tamaño del grupo
     * @return lista de juegos; vacía si no hay coincidencias
     */
    List<Juego> buscarParaGrupo(int jugadores);

    /**
     * El juego más corto de una categoría (si empatan, el de menor ID).
     *
     * @param categoria categoría exacta
     * @return el juego, o vacío si la categoría no tiene juegos
     */
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);

    /**
     * Categorías con al menos ese número de juegos, de más a menos juegos y luego por nombre.
     *
     * @param minimo número mínimo de juegos
     * @return lista de categorías con su total; vacía si ninguna llega
     */
    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
