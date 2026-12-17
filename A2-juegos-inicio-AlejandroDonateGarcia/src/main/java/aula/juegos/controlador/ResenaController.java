package aula.juegos.controlador;

import aula.juegos.dto.ResenaRequest;
import aula.juegos.dto.ResenaResponse;
import aula.juegos.mapper.ResenaMapper;
import aula.juegos.modelo.Resena;
import aula.juegos.servicio.ResenaServicio;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Reseñas de un juego. Solo existe con el perfil jpa, porque necesita tablas relacionadas. */
@RestController
@Profile("jpa")
@RequestMapping("/api/juegos/{juegoId}/resenas")
public class ResenaController {
    private final ResenaServicio servicio;

    public ResenaController(ResenaServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<ResenaResponse> listar(@PathVariable("juegoId") @Positive long juegoId) {
        return ResenaMapper.aRespuestas(servicio.listar(juegoId));
    }

    @GetMapping("/{resenaId}")
    public ResenaResponse buscar(@PathVariable("juegoId") @Positive long juegoId,
                                 @PathVariable("resenaId") @Positive long resenaId) {
        return ResenaMapper.aRespuesta(servicio.buscar(juegoId, resenaId));
    }

    @PostMapping
    public ResponseEntity<ResenaResponse> escribir(@PathVariable("juegoId") @Positive long juegoId,
                                                   @Valid @RequestBody ResenaRequest peticion) {
        Resena creada = servicio.escribir(ResenaMapper.aDominio(juegoId, peticion));
        URI ubicacion = URI.create("/api/juegos/" + juegoId + "/resenas/" + creada.getId());
        return ResponseEntity.created(ubicacion).body(ResenaMapper.aRespuesta(creada));
    }
}
