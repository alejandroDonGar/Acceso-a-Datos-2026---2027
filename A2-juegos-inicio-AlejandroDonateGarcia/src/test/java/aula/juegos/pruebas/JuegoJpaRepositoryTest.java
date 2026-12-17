package aula.juegos.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import aula.juegos.modelo.Juego;
import aula.juegos.persistencia.jpa.DesarrolladoraEntityRepository;
import aula.juegos.persistencia.jpa.JuegoJpaRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

/**
 * Prueba de la capa JPA: Spring solo crea JPA, los repositorios de Spring Data y tu JuegoJpaRepository.
 * replace = NONE: se usa SQLite (un archivo en target/), no una base de datos en memoria.
 * Cada prueba va en una transacción que se deshace al terminar.
 * Ejecuta: mvn test -Dtest=JuegoJpaRepositoryTest
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("jpa")
@Import(JuegoJpaRepository.class)
@TestPropertySource(properties = "spring.datasource.url=jdbc:sqlite:target/prueba-jpa.sqlite3")
class JuegoJpaRepositoryTest {

    @Autowired
    private JuegoJpaRepository repositorio;

    @Autowired
    private DesarrolladoraEntityRepository desarrolladoras;

    @Test
    void createAsignaIdYReutilizaLaDesarrolladora() {
        long antes = desarrolladoras.count();
        Juego creado = repositorio.create(new Juego(null, "Torre de Cristal", "Puzle", new BigDecimal("4.99"), "Lumen Games"));
        assertTrue(creado.getId() > 0);
        // «Lumen Games» ya estaba en jpa-datos.sql: no se crea otra fila
        assertEquals(antes, desarrolladoras.count());
    }

    @Test
    void deleteBorraElJuego() {
        Juego creado = repositorio.create(new Juego(null, "Nave Efímera", "Arcade", new BigDecimal("2.99"), "Nube Roja"));
        assertTrue(repositorio.delete(creado.getId()));
        assertTrue(repositorio.findById(creado.getId()).isEmpty());
    }
}
