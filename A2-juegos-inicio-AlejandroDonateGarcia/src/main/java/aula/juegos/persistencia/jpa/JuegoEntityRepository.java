package aula.juegos.persistencia.jpa;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data: acceso a la tabla juegos. */
public interface JuegoEntityRepository extends JpaRepository<JuegoEntity, Long> {

    List<JuegoEntity> findAllByOrderByIdAsc();
}
