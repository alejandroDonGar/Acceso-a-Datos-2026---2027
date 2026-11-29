package aula.tareas.service;

import aula.tareas.api.TareaRequest;
import aula.tareas.modelo.Tarea;
import java.util.List;
import java.util.Optional;

/**
 * Casos de uso de las tareas. Hay una implementación por tecnología y cada una usa
 * el repositorio de la suya. No lanza excepciones: un ID inexistente se indica con
 * {@code Optional.empty()} o {@code false}.
 *
 * @author AlejandroDonGar
 */
public interface ITareaService {

    /**
     * Lista todas las tareas.
     *
     * @return lista de tareas; puede estar vacía
     */
    List<Tarea> listar();

    /**
     * Busca una tarea por su identificador.
     *
     * @param id identificador de la tarea
     * @return la tarea, o {@code Optional.empty()} si el ID no existe
     */
    Optional<Tarea> buscar(long id);

    /**
     * Da de alta una tarea. Se ignora el {@code id} de la petición: lo asigna el almacenamiento.
     *
     * @param request petición con el título (ya validado por el controlador)
     * @return la tarea guardada con su identificador
     */
    Tarea crear(TareaRequest request);

    /**
     * Cambia el título de una tarea. Manda el ID de la URL, no el del cuerpo.
     *
     * @param id      identificador de la tarea (de la URL)
     * @param request petición con el título nuevo
     * @return la tarea actualizada, o {@code Optional.empty()} si el ID no existe
     */
    Optional<Tarea> actualizar(long id, TareaRequest request);

    /**
     * Elimina una tarea.
     *
     * @param id identificador de la tarea
     * @return {@code true} si se eliminó; {@code false} si el ID no existe
     */
    boolean eliminar(long id);
}
