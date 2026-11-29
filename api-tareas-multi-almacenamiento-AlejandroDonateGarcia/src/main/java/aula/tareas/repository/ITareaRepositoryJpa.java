package aula.tareas.repository;

import aula.tareas.entity.TareaEntityOrm;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de Spring Data JPA para la tabla tareas_orm. No lleva código: Spring
 * genera la implementación con {@code findAll}, {@code findById} (vacío si el ID no
 * existe), {@code save} (inserta si el ID es {@code null} y devuelve la entidad con el
 * ID generado; si no, actualiza), {@code existsById} y {@code deleteById}.
 * Solo lo usa {@link TareaRepositoryOrm}, que lo envuelve para cumplir {@link ITareaRepository}.
 *
 * <p>Tipos genéricos: {@code TareaEntityOrm} es la entidad y {@code Long} el tipo de su {@code @Id}.
 *
 * @author AlejandroDonGar
 */
public interface ITareaRepositoryJpa extends JpaRepository<TareaEntityOrm, Long> {
}
