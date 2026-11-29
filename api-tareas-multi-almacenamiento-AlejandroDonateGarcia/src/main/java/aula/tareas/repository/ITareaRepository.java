package aula.tareas.repository;

import aula.tareas.modelo.Tarea;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de tareas. Cada tecnología (CSV, JSON, XML, JDBC, ORM)
 * tiene su implementación; el servicio solo conoce esta interfaz.
 *
 * @author AlejandroDonGar
 */
public interface ITareaRepository {

    /**
     * Devuelve todas las tareas guardadas.
     *
     * @return lista de tareas; vacía (nunca {@code null}) si no hay ninguna
     */
    List<Tarea> findAll();

    /**
     * Busca una tarea por su identificador.
     *
     * @param id identificador de la tarea
     * @return la tarea, o {@code Optional.empty()} si el ID no existe
     */
    Optional<Tarea> findById(long id);

    /**
     * Guarda una tarea nueva. El almacenamiento le asigna el identificador.
     *
     * @param tarea tarea con identificador {@code null} y su nombre
     * @return la tarea guardada, ya con su identificador
     */
    Tarea create(Tarea tarea);

    /**
     * Sustituye el nombre de una tarea existente. Nunca crea tareas nuevas.
     *
     * @param tarea tarea con el identificador a modificar y el nombre nuevo
     * @return la tarea actualizada, o {@code Optional.empty()} si el ID no existe
     */
    Optional<Tarea> update(Tarea tarea);

    /**
     * Elimina una tarea.
     *
     * @param id identificador de la tarea
     * @return {@code true} si se eliminó; {@code false} si el ID no existe
     */
    boolean delete(long id);
}
