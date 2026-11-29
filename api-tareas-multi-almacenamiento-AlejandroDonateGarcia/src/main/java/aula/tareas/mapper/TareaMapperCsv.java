package aula.tareas.mapper;

import aula.tareas.entity.TareaEntityCsv;
import aula.tareas.modelo.Tarea;

/**
 * Frontera dominio - persistencia CSV: identificador/nombre ↔ idTarea/nombreTarea.
 *
 * @author AlejandroDonGar
 */
public final class TareaMapperCsv {
    private TareaMapperCsv() {}

    public static TareaEntityCsv toEntity(Tarea tarea) {
        return new TareaEntityCsv(tarea.identificador(), tarea.nombre());
    }

    public static Tarea toDomain(TareaEntityCsv entity) {
        return new Tarea(entity.getIdTarea(), entity.getNombreTarea());
    }
}
