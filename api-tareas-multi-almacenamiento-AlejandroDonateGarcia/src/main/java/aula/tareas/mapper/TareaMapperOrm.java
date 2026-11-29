package aula.tareas.mapper;

import aula.tareas.entity.TareaEntityOrm;
import aula.tareas.modelo.Tarea;

/**
 * Clase TareaMapperOrm.
 * Pasa una tarea a su forma en ORM y al revés.
 *
 * @author AlejandroDonGar
 */
public final class TareaMapperOrm {
    private TareaMapperOrm() {}

    public static TareaEntityOrm toEntity(Tarea tarea) {
        return new TareaEntityOrm(tarea.identificador(), tarea.nombre());
    }

    public static Tarea toDomain(TareaEntityOrm entity) {
        return new Tarea(entity.getIdTarea(), entity.getNombreTarea());
    }
}
