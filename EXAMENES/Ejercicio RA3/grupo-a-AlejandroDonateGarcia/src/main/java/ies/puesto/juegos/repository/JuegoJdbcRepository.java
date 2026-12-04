package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.mapper.JuegoDominioMapper;
import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import jdk.jfr.Registered;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JuegoJdbcRepository implements IJuegoRepository {
    private final JdbcTemplate jdbc;
    private final JuegoRowMapper rowMapper = new JuegoRowMapper();

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
    @Override
    public Optional<Juego> buscarPorId(long id) {
        return jdbc.query("SELECT * FROM juegos WHERE id = ?", rowMapper, id)
                .stream()
                .findFirst()
                .map(JuegoEntityMapper::toDomain);
    }

    @Override
    public long insertar(DatosJuego datos) {
        Long id = jdbc.queryForObject("INSERT INTO juegos(nombre, categoria, precio_centimos," +
                "min_jugadores, max_jugadores, duracion_minutos) VALUES(?,?,?,?,?,?) RETURNING id",
                Long.class,
                datos.nombreSolicitado(),
                datos.categoriaSolicitada(),
                datos.precioSolicitado(),
                datos.minJugadoresSolicitado(),
                datos.maxJugadoresSolicitado(),
                datos.duracionSolicitada());
        if(id == null) {
            return 0;
        }
        return id;
    }

    @Override
    public boolean eliminar(long id) {
        return jdbc.update("DELETE FROM juegos WHERE id=?", id) == 1;
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        return jdbc.query("SELECT * FROM juegos WHERE categoria = ? AND duracion_minutos >= ? ORDER by categoria, id",
                rowMapper, categoria, maxMinutos)
                .stream()
                .map(JuegoEntityMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Juego> buscarMasLargoParaGrupo(int jugadores, int presupuestoCentimos) {
        return jdbc.query("SELECT * FROM juegos WHERE ? BETWEEN min_jugadores AND max_jugadores ORDER BY ?, id",
                rowMapper, jugadores, presupuestoCentimos)
                .stream()
                .findFirst()
                .map(JuegoEntityMapper::toDomain);
    }
}
