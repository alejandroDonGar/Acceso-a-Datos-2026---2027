package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juegos")
@Tag(name = "juegos", description = "Catalogo de juegos en sqlite")
public class JuegoJdbcController {
    private final IJuegoService servicio;

    public JuegoJdbcController(IJuegoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca un juego por un identificador")
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Busca un juego por su identificador")
    )
    public JuegoResponse buscarPorId(@PathVariable("id") long id) {
        Juego juego = servicio.buscarPorId(id).get();
        return JuegoApiMapper.toApi(juego);
    }

    @PostMapping
    @Operation(summary = "Crea un juego")@ApiResponses({
            @ApiResponse(responseCode = "201", description = "Juego creado"),
            @ApiResponse(responseCode = "400", description = "ID invalido", content = @Content)
    })
    public ResponseEntity<JuegoResponse> insertar(@RequestBody JuegoRequest request) {
        Juego juego = servicio.insertar(JuegoApiMapper.toDomain(request));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(juego.getIdentificador())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(JuegoApiMapper.toApi(juego));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un juego")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Juego eliminado"),
            @ApiResponse(responseCode = "400", description = "ID invalido", content = @Content),
            @ApiResponse(responseCode = "404", description = "No hay ningun juego con ese ID")
    })
    public ResponseEntity<Void> eliminar(@PathVariable("id") long id) {
        Optional<Juego> juego = servicio.buscarPorId(id);
        if(juego.isPresent()) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    @Operation(summary = "Busca juegos por su categoria y duracion maxima")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de juegos, puede ser vacia([])"),
            @ApiResponse(responseCode = "400", description = "Parametro inexistente", content = @Content)
    })
    public List<JuegoResponse> buscarPorCategoriaYDuracion(@RequestParam("categoria") String categoria, @RequestParam("maxMinutos") int maxMinutos) {
        return servicio.buscarPorCategoriaYDuracion(categoria, maxMinutos)
                .stream()
                .map(JuegoApiMapper::toApi)
                .toList();
    }

    @GetMapping("/busquedas/mas-largo-para-grupo")
    @Operation(summary = "Busca los juegos mas largos para mas de 'x' personas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de juegos, puede salir vacia([])"),
            @ApiResponse(responseCode = "400", description = "Parametro inexistente", content = @Content)
    })
    public JuegoResponse buscarMasLargoParaGrupo(@RequestParam("jugadores") int jugadores, @RequestParam("presupuestoCentimos") int presupuestoCentimos) {
        //Optional<Juego> a = servicio.buscarMasLargoParaGrupo(jugadores, presupuestoCentimos);
        //Juego juego = a.get();
        return null;
    }
}
