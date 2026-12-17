package aula.juegos.comprobador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.ActiveProfiles;

/** Ejecuta: mvn test -Dtest=ComprobarJdbc */
@ActiveProfiles("jdbc")
class ComprobarJdbc extends ContratoJuegos {
    @Autowired
    private JdbcClient jdbc;

    @Override
    protected void vaciar() {
        jdbc.sql("DELETE FROM juegos_jdbc").update();
    }

    @Override
    protected boolean estaGuardado(String texto) {
        return jdbc.sql("SELECT COUNT(*) FROM juegos_jdbc WHERE titulo = ?").param(texto)
                .query(Integer.class).single() > 0;
    }

    @Override
    protected String nombre() {
        return "JDBC";
    }
}
