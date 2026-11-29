package aula.tareas.repository;

import aula.tareas.entity.TareaEntityOrm;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interfaz ITareaRepositoryJpa.
 * Guarda y lee tareas en la base de datos con JPA.
 *
 * @author AlejandroDonGar
 */
public interface ITareaRepositoryJpa extends JpaRepository<TareaEntityOrm, Long> {
}
