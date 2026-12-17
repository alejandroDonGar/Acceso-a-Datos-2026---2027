package aula.juegos.comprobador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

/**
 * El mismo contrato HTTP para los cinco almacenamientos. Cada subclase activa un perfil.
 * Imprime [ OK ] o [FALLO] con una pista, y al final cuántas comprobaciones se han superado.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Import(AutenticacionDePrueba.class)   // A2: las peticiones del contrato llevan las credenciales de admin
@TestPropertySource(properties = "spring.datasource.url=jdbc:sqlite:target/comprobador-juegos.sqlite3")
abstract class ContratoJuegos {
    protected static final String API = "/api/juegos";
    protected static final String NUEVO =
            "{\"titulo\":\"Torre de Cristal\",\"genero\":\"Puzle\",\"precio\":4.99,\"desarrolladora\":\"Lumen Games\"}";
    protected static final String CAMBIADO =
            "{\"titulo\":\"Torre de Cristal\",\"genero\":\"Puzle\",\"precio\":2.99,\"desarrolladora\":\"Nube Roja\"}";
    protected static final String GENERO_MAL =
            "{\"titulo\":\"Torre de Cristal\",\"genero\":\"puzle\",\"precio\":4.99,\"desarrolladora\":\"Lumen Games\"}";
    protected static final String INVALIDO =
            "{\"titulo\":\"\",\"genero\":\"Puzle\",\"precio\":-1,\"desarrolladora\":\"Lumen Games\"}";

    @Autowired
    protected MockMvc mvc;

    private int total;
    private int superadas;
    protected String ruta;

    /** Deja el almacenamiento vacío antes de comprobar. */
    protected abstract void vaciar() throws Exception;

    /** true si el texto está guardado de verdad en el fichero o en la tabla. */
    protected abstract boolean estaGuardado(String texto) throws Exception;

    protected abstract String nombre();

    /** Comprobaciones extra de un almacenamiento concreto (las reseñas en JPA). */
    protected void comprobacionesExtra() {
    }

    @BeforeEach
    void prepararAlmacenamiento() throws Exception {
        vaciar();
    }

    @Test
    void comprobarContrato() {
        System.out.println();
        System.out.println("=== COMPROBADOR LECCIÓN 09 · almacenamiento " + nombre() + " ===");

        comprobar("GET /api/juegos con el almacenamiento vacío devuelve 200 y []",
                "Revisa findAll() y readAll(): si no hay datos deben devolver una lista vacía, no null.",
                () -> mvc.perform(get(API)).andExpect(status().isOk()).andExpect(content().json("[]")));

        comprobar("POST crea el juego: 201, cabecera Location y título en el cuerpo",
                "Revisa create(): el juego tiene que volver con el id que asigna el almacenamiento.",
                () -> ruta = mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON).content(NUEVO))
                        .andExpect(status().isCreated())
                        .andExpect(header().exists("Location"))
                        .andExpect(jsonPath("$.titulo").value("Torre de Cristal"))
                        .andReturn().getResponse().getHeader("Location"));

        comprobar("El juego creado se ha guardado de verdad en el almacenamiento",
                "Revisa writeAll() o el INSERT: la API responde bien, pero el dato no llega al fichero o a la tabla.",
                () -> assertTrue(estaGuardado("Torre de Cristal"), "no aparece «Torre de Cristal»"));

        comprobar("GET de la ruta de Location devuelve el mismo juego con su desarrolladora",
                "Revisa findById() y el mapper que convierte lo guardado en Juego.",
                () -> mvc.perform(get(ruta)).andExpect(status().isOk())
                        .andExpect(jsonPath("$.desarrolladora").value("Lumen Games")));

        comprobar("POST con título vacío y precio negativo devuelve 400 con la lista de errores",
                "Revisa que el controlador tiene @Valid delante de @RequestBody.",
                () -> mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON).content(INVALIDO))
                        .andExpect(status().isBadRequest())
                        .andExpect(jsonPath("$.errores.length()").value(2)));

        comprobar("POST con el género en minúsculas («puzle») devuelve 400 y señala el campo genero",
                "Revisa @Pattern en el componente genero de JuegoRequest.",
                () -> mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON).content(GENERO_MAL))
                        .andExpect(status().isBadRequest())
                        .andExpect(jsonPath("$.errores[0].campo").value("genero")));

        comprobar("GET /api/juegos/-5 devuelve 400: el id tiene que ser positivo",
                "Revisa @Positive en el @PathVariable de buscar en JuegoController.",
                () -> mvc.perform(get(API + "/-5")).andExpect(status().isBadRequest()));

        comprobar("PUT cambia el precio y la desarrolladora del juego",
                "Revisa update(): hay que sustituir el juego que tiene ese id y devolver true.",
                () -> mvc.perform(put(ruta).contentType(MediaType.APPLICATION_JSON).content(CAMBIADO))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.precio").value(2.99))
                        .andExpect(jsonPath("$.desarrolladora").value("Nube Roja")));

        comprobar("La lista tiene un solo juego después del PUT",
                "Si hay dos, update() ha añadido una copia en lugar de sustituir el juego.",
                () -> mvc.perform(get(API)).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1)));

        comprobar("GET de un juego que no existe devuelve 404 con ProblemDetail",
                "Revisa que findById() devuelve Optional.empty() y no lanza otra excepción.",
                () -> mvc.perform(get(API + "/999999")).andExpect(status().isNotFound())
                        .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)));

        comprobacionesExtra();

        comprobar("DELETE devuelve 204 y después el juego ya no existe",
                "Revisa delete(): tiene que devolver true si ha borrado y false si no había nada.",
                () -> {
                    mvc.perform(delete(ruta)).andExpect(status().isNoContent());
                    mvc.perform(get(ruta)).andExpect(status().isNotFound());
                });

        System.out.println("PRUEBAS SUPERADAS: " + superadas + " / " + total);
        System.out.println();
        assertEquals(total, superadas, "Hay comprobaciones en [FALLO]: lee las pistas de arriba.");
    }

    protected void comprobar(String que, String pista, Comprobacion comprobacion) {
        total++;
        try {
            comprobacion.ejecutar();
            superadas++;
            System.out.println("[ OK ]   " + que);
        } catch (Throwable error) {
            System.out.println("[FALLO]  " + que);
            System.out.println("         Pista: " + pista);
            String detalle = String.valueOf(error.getMessage()).lines().findFirst().orElse("");
            System.out.println("         Detalle: " + detalle);
        }
    }

    @FunctionalInterface
    protected interface Comprobacion {
        void ejecutar() throws Exception;
    }
}
