package aula.juegos.pruebas;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import aula.juegos.controlador.JuegoController;
import aula.juegos.error.RecursoNoEncontradoException;
import aula.juegos.modelo.Juego;
import aula.juegos.servicio.JuegoServicio;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Prueba de la capa web: Spring solo crea el controlador, ErroresRest y Jackson.
 * El servicio es un simulacro (mock): tú decides qué devuelve.
 * Ejecuta: mvn test -Dtest=JuegoControllerWebTest
 */
@WebMvcTest(JuegoController.class)
@AutoConfigureMockMvc(addFilters = false)   // A2: esta prueba mira la capa web, no la seguridad
class JuegoControllerWebTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private JuegoServicio servicio;

    @Test
    void buscarDevuelveElJuegoEnJson() throws Exception {
        when(servicio.buscar(2)).thenReturn(new Juego(2L, "Castillo de Bits", "Aventura", new BigDecimal("9.99"), "Lumen Games"));
        mvc.perform(get("/api/juegos/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Castillo de Bits"));
    }

    @Test
    void siElServicioLanzaNoEncontradoLaRespuestaEs404() throws Exception {
        when(servicio.buscar(99)).thenThrow(new RecursoNoEncontradoException("No existe ningún juego con id 99."));
        mvc.perform(get("/api/juegos/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void unIdNegativoResponde400SinLlamarAlServicio() throws Exception {
        mvc.perform(get("/api/juegos/-1")).andExpect(status().isBadRequest());
    }
}
