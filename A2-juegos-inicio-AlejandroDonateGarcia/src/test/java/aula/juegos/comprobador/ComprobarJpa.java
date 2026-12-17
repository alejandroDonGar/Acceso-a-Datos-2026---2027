package aula.juegos.comprobador;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.ActiveProfiles;

/** Ejecuta: mvn test -Dtest=ComprobarJpa */
@ActiveProfiles("jpa")
class ComprobarJpa extends ContratoJuegos {
    private static final String RESENA = "{\"autor\":\"Marta\",\"puntuacion\":5,\"comentario\":\"Muy bueno\"}";
    private static final String AUTOR_MAL = "{\"autor\":\"Marta Pérez\",\"puntuacion\":4,\"comentario\":\"Bien\"}";
    private static final String RESENA_MALA = "{\"autor\":\"Marta\",\"puntuacion\":9,\"comentario\":\"Le pongo un 9\"}";

    @Autowired
    private JdbcClient jdbc;

    @Override
    protected void vaciar() {
        jdbc.sql("DELETE FROM resenas").update();
        jdbc.sql("DELETE FROM juegos").update();
        jdbc.sql("DELETE FROM desarrolladoras").update();
    }

    @Override
    protected boolean estaGuardado(String texto) {
        return jdbc.sql("SELECT COUNT(*) FROM juegos WHERE titulo = ?").param(texto)
                .query(Integer.class).single() > 0;
    }

    @Override
    protected String nombre() {
        return "JPA (3 tablas)";
    }

    @Override
    protected void comprobacionesExtra() {
        comprobar("La desarrolladora está en su propia tabla y no se repite",
                "Revisa buscarOCrear() en JuegoJpaRepository: busca la desarrolladora por nombre antes de crearla.",
                () -> assertEquals(1, jdbc.sql("SELECT COUNT(*) FROM desarrolladoras WHERE nombre = 'Nube Roja'")
                        .query(Integer.class).single()));

        comprobar("POST de una reseña devuelve 201 con Location",
                "Revisa ResenaJpaRepository.create(): la reseña necesita la entidad del juego.",
                () -> mvc.perform(post(ruta + "/resenas").contentType(MediaType.APPLICATION_JSON).content(RESENA))
                        .andExpect(status().isCreated())
                        .andExpect(header().exists("Location")));

        comprobar("GET de las reseñas del juego devuelve una lista con una reseña",
                "Revisa findByJuegoIdOrderByIdAsc en ResenaEntityRepository.",
                () -> mvc.perform(get(ruta + "/resenas")).andExpect(status().isOk())
                        .andExpect(jsonPath("$.length()").value(1))
                        .andExpect(jsonPath("$[0].puntuacion").value(5)));

        comprobar("Una reseña con puntuación 9 devuelve 400",
                "Revisa @Min(1) y @Max(5) en ResenaRequest y @Valid en el controlador.",
                () -> mvc.perform(post(ruta + "/resenas").contentType(MediaType.APPLICATION_JSON).content(RESENA_MALA))
                        .andExpect(status().isBadRequest()));

        comprobar("Un autor con espacio y tilde («Marta Pérez») devuelve 400",
                "Revisa @Pattern en el componente autor de ResenaRequest.",
                () -> mvc.perform(post(ruta + "/resenas").contentType(MediaType.APPLICATION_JSON).content(AUTOR_MAL))
                        .andExpect(status().isBadRequest())
                        .andExpect(jsonPath("$.errores[0].campo").value("autor")));
    }
}
