package aula.juegos.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.test.LocalServerPort;
import org.springframework.http.HttpStatusCode;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.client.RestClient;

/**
 * Prueba de integración: la aplicación entera arranca con Tomcat en un puerto libre
 * y la prueba le hace peticiones HTTP de verdad, como haría curl.
 * Ejecuta: mvn test -Dtest=ApiIntegracionTest
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("memoria")
class ApiIntegracionTest {

    @LocalServerPort
    private int puerto;

    private RestClient cliente() {
        return RestClient.create("http://localhost:" + puerto);
    }

    @Test
    void laColeccionRespondeJson() {
        var respuesta = cliente().get().uri("/api/juegos").retrieve().toEntity(String.class);
        assertEquals(200, respuesta.getStatusCode().value());
        assertTrue(respuesta.getHeaders().getContentType().toString().startsWith("application/json"));
    }

    @Test
    void unJuegoQueNoExisteResponde404ConProblemDetail() {
        var respuesta = cliente().get().uri("/api/juegos/999999").retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (peticion, r) -> { })
                .toEntity(String.class);
        assertEquals(404, respuesta.getStatusCode().value());
        assertTrue(respuesta.getHeaders().getContentType().toString().startsWith("application/problem+json"));
    }
}
