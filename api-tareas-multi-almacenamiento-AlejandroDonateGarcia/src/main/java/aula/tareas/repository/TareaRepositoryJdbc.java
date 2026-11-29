package aula.tareas.repository;

import aula.tareas.entity.TareaEntityJdbc;
import aula.tareas.mapper.TareaMapperJdbc;
import aula.tareas.modelo.Tarea;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de tareas sobre la tabla tareas_jdbc con {@link JdbcTemplate} y consultas con {@code ?}.
 *
 * @author AlejandroDonGar
 */
@Repository
@Qualifier("tareaRepositoryJdbc")
public class TareaRepositoryJdbc implements ITareaRepository {
    private static final String SELECT = "SELECT id, titulo FROM tareas_jdbc";

    // ResultSet → entidad, leyendo las columnas por nombre (JdbcTemplate lo llama una vez por fila)
    private static final RowMapper<TareaEntityJdbc> ROW_MAPPER =
            (rs, numFila) -> new TareaEntityJdbc(rs.getLong("id"), rs.getString("titulo"));

    private final JdbcTemplate jdbc;

    public TareaRepositoryJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Tarea> findAll() {
        return jdbc.query(SELECT + " ORDER BY id", ROW_MAPPER).stream()
                .map(TareaMapperJdbc::toDomain)
                .toList();
    }

    @Override
    public Optional<Tarea> findById(long id) {
        // query + findFirst en vez de queryForObject, que lanza excepción si no hay fila
        return jdbc.query(SELECT + " WHERE id = ?", ROW_MAPPER, id).stream()
                .findFirst()
                .map(TareaMapperJdbc::toDomain);
    }

    @Override
    public Tarea create(Tarea tarea) {
        TareaEntityJdbc entity = TareaMapperJdbc.toEntity(tarea);
        // RETURNING id devuelve el id que acaba de generar SQLite en la misma sentencia
        Long id = jdbc.queryForObject("INSERT INTO tareas_jdbc (titulo) VALUES (?) RETURNING id",
                Long.class, entity.nombreTarea());
        return TareaMapperJdbc.toDomain(new TareaEntityJdbc(id, entity.nombreTarea()));
    }

    @Override
    public Optional<Tarea> update(Tarea tarea) {
        TareaEntityJdbc entity = TareaMapperJdbc.toEntity(tarea);
        // el id va el último porque es el ? del WHERE
        int filas = jdbc.update("UPDATE tareas_jdbc SET titulo = ? WHERE id = ?",
                entity.nombreTarea(), entity.idTarea());
        return filas == 1 ? Optional.of(tarea) : Optional.empty();
    }

    @Override
    public boolean delete(long id) {
        return jdbc.update("DELETE FROM tareas_jdbc WHERE id = ?", id) == 1;
    }
}
