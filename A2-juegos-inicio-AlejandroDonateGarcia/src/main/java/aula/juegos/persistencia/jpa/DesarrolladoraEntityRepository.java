package aula.juegos.persistencia.jpa;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data genera la implementación. findByNombre se deduce del nombre del método. */
public interface DesarrolladoraEntityRepository extends JpaRepository<DesarrolladoraEntity, Long> {

    Optional<DesarrolladoraEntity> findByNombre(String nombre);
}
