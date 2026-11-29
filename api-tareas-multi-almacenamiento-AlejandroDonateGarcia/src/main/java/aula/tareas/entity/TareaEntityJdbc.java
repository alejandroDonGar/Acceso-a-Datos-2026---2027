package aula.tareas.entity;

/**
 * Fila de la tabla tareas_jdbc. Es un record porque solo transporta los datos
 * del ResultSet y no se modifica.
 *
 * @author AlejandroDonGar
 */
public record TareaEntityJdbc(Long idTarea, String nombreTarea) {}
