package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.ResumenCategoria;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clase ResumenCategoriaRowMapper.
 * Lee una fila del resumen por categoría.
 *
 * @author AlejandroDonGar
 */
public final class ResumenCategoriaRowMapper implements RowMapper<ResumenCategoria> {

    @Override
    public ResumenCategoria mapRow(ResultSet rs, int rowNum) throws SQLException {
        // los nombres son los alias del SELECT agrupado
        return new ResumenCategoria(rs.getString("categoria"), rs.getLong("total_juegos"));
    }
}
