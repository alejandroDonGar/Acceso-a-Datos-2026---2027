package aula.juegos.comprobador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

/** Comprobador de la lección A2. Ejecuta: mvn test -Dtest=ComprobarSeguridad */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("memoria")
@TestPropertySource(properties = "spring.datasource.url=jdbc:sqlite:target/comprobador-seguridad.sqlite3")
class ComprobarSeguridad {
    private static final String API = "/api/juegos";
    private static final String NUEVO =
            "{\"titulo\":\"Prueba de Seguridad\",\"genero\":\"Puzle\",\"precio\":1.00,\"desarrolladora\":\"Lumen Games\"}";
    private static final String ANA = AutenticacionDePrueba.basic("ana", "ana123");
    private static final String ADMIN = AutenticacionDePrueba.basic("admin", "admin123");

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ApplicationContext contexto;

    @Autowired
    private JdbcClient jdbc;

    private int total;
    private int superadas;
    private String creado;

    private void comprobar(String que, String pista, Runnable0 prueba) {
        total++;
        try {
            prueba.run();
            superadas++;
            System.out.println("[ OK ]   " + que);
        } catch (Throwable e) {
            System.out.println("[FALLO]  " + que);
            System.out.println("         Pista: " + pista);
            System.out.println("         Detalle: " + String.valueOf(e.getMessage()).lines().findFirst().orElse(""));
        }
    }

    @Test
    void comprobarSeguridad() {
        System.out.println();
        System.out.println("=== COMPROBADOR LECCIÓN A2 · Seguridad ===");
        comprobar("El codificador de claves es BCrypt (TODO 1)", "El bean PasswordEncoder devuelve new BCryptPasswordEncoder().",
                () -> assertTrue(contexto.getBean(PasswordEncoder.class) instanceof BCryptPasswordEncoder));
        comprobar("La clave de admin se guarda como hash BCrypt, no en claro (TODO 5)", "Guarda codificador.encode(clave), nunca la clave.",
                () -> assertTrue(jdbc.sql("SELECT clave_hash FROM usuarios WHERE nombre = 'admin'").query(String.class).single().startsWith("$2")));
        comprobar("GET /api/juegos sin credenciales responde 200: leer es libre", "requestMatchers(HttpMethod.GET, \"/api/**\").permitAll().",
                () -> mvc.perform(get(API)).andExpect(status().isOk()));
        comprobar("POST sin credenciales responde 401 (TODO 2)", "Activa httpBasic: sin un mecanismo de autenticación, Spring no sabe pedir credenciales.",
                () -> mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON).content(NUEVO)).andExpect(status().isUnauthorized()));
        comprobar("POST con una clave incorrecta responde 401", "UsuarioDetailsService devuelve el hash y Spring compara con BCrypt.",
                () -> mvc.perform(post(API).header(HttpHeaders.AUTHORIZATION, AutenticacionDePrueba.basic("ana", "mal"))
                        .contentType(MediaType.APPLICATION_JSON).content(NUEVO)).andExpect(status().isUnauthorized()));
        comprobar("POST como ana (JUGADOR) responde 201 (TODO 2 y 4)", "loadUserByUsername tiene que devolver el usuario con su hash y su rol.",
                () -> creado = mvc.perform(post(API).header(HttpHeaders.AUTHORIZATION, ANA)
                        .contentType(MediaType.APPLICATION_JSON).content(NUEVO))
                        .andExpect(status().isCreated()).andReturn().getResponse().getHeader("Location"));
        comprobar("DELETE como ana responde 403: solo ADMIN borra (TODO 3)", "requestMatchers(HttpMethod.DELETE, \"/api/**\").hasRole(\"ADMIN\"), antes de anyRequest().",
                () -> mvc.perform(delete(creado).header(HttpHeaders.AUTHORIZATION, ANA)).andExpect(status().isForbidden()));
        comprobar("DELETE como admin responde 204", "El usuario admin tiene el rol ADMIN.",
                () -> mvc.perform(delete(creado).header(HttpHeaders.AUTHORIZATION, ADMIN)).andExpect(status().isNoContent()));
        comprobar("El contrato OpenAPI declara el esquema de seguridad basic (TODO 6)", "Añade el SecurityScheme \"basic\" y addSecurityItem en OpenApiConfig.",
                () -> mvc.perform(get("/v3/api-docs")).andExpect(jsonPath("$.components.securitySchemes.basic.scheme").value("basic")));
        System.out.println("PRUEBAS SUPERADAS: " + superadas + " / " + total);
        assertEquals(total, superadas, "Hay comprobaciones en [FALLO]: lee las pistas.");
    }

    @FunctionalInterface
    interface Runnable0 {
        void run() throws Exception;
    }
}
