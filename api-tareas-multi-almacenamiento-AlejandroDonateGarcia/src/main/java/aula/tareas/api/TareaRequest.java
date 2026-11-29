package aula.tareas.api;

import jakarta.validation.constraints.NotBlank;

/**
 * Record TareaRequest.
 * Lo que llega en una petición para crear o cambiar una tarea.
 *
 * @author AlejandroDonGar
 */
public record TareaRequest(Long id, @NotBlank String titulo) {}
