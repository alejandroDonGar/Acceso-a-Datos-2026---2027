package aula.tareas.mapper;

import aula.tareas.api.TareaRequest;
import aula.tareas.modelo.Tarea;

/**
 * Clase TareaMapperServicio.
 * Pasa una petición a una tarea.
 *
 * @author AlejandroDonGar
 */
public final class TareaMapperServicio {
    private TareaMapperServicio() {}

    // Alta: el id va a null porque lo asigna el almacenamiento (aunque el JSON traiga uno)
    public static Tarea toDomain(TareaRequest request) {
        return new Tarea(null, request.titulo());
    }

    // Actualización: manda el id de la URL, no el del cuerpo
    public static Tarea toDomain(long id, TareaRequest request) {
        return new Tarea(id, request.titulo());
    }
}
