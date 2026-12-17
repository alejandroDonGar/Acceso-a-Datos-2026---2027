package aula.juegos.comprobador;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.MockMvcBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;

/** Para los comprobadores de la lección 09: cada petición de MockMvc lleva por defecto las credenciales de admin. */
@TestConfiguration
class AutenticacionDePrueba {

    static String basic(String usuario, String clave) {
        return "Basic " + Base64.getEncoder().encodeToString((usuario + ":" + clave).getBytes(StandardCharsets.UTF_8));
    }

    @Bean
    MockMvcBuilderCustomizer autenticarComoAdmin() {
        return builder -> builder.defaultRequest(get("/").header(HttpHeaders.AUTHORIZATION, basic("admin", "admin123")));
    }
}
