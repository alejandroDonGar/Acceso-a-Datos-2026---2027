package aula.tareas.repository;

import aula.tareas.entity.TareaEntityOrm;
import aula.tareas.mapper.TareaMapperOrm;
import aula.tareas.modelo.Tarea;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de tareas sobre la tabla tareas_orm. Envuelve a {@link ITareaRepositoryJpa}
 * para que el servicio siga trabajando con {@link Tarea} y no con la entidad JPA.
 *
 * @author AlejandroDonGar
 */
@Repository
@Qualifier("tareaRepositoryOrm")
public class TareaRepositoryOrm implements ITareaRepository {
    private final ITareaRepositoryJpa jpa;

    public TareaRepositoryOrm(ITareaRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Tarea> findAll() {
        return jpa.findAll().stream().map(TareaMapperOrm::toDomain).toList();
    }

    @Override
    public Optional<Tarea> findById(long id) {
        return jpa.findById(id).map(TareaMapperOrm::toDomain);
    }

    @Override
    public Tarea create(Tarea tarea) {
        // con id null, save hace un INSERT y devuelve la entidad con el id generado
        TareaEntityOrm entity = jpa.save(TareaMapperOrm.toEntity(tarea));
        return TareaMapperOrm.toDomain(entity);
    }

    @Override
    public Optional<Tarea> update(Tarea tarea) {
        // sin esta comprobación, save insertaría una tarea nueva si el id no existe
        if (!jpa.existsById(tarea.identificador())) {
            return Optional.empty();
        }
        TareaEntityOrm entity = jpa.save(TareaMapperOrm.toEntity(tarea));
        return Optional.of(TareaMapperOrm.toDomain(entity));
    }

    @Override
    public boolean delete(long id) {
        if (!jpa.existsById(id)) {
            return false;
        }
        jpa.deleteById(id);
        return true;
    }
}
