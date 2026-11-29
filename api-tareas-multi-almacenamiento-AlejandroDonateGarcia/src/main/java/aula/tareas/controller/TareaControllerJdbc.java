package aula.tareas.controller;

import aula.tareas.api.TareaRequest;
import aula.tareas.api.TareaResponse;
import aula.tareas.mapper.TareaMapperApi;
import aula.tareas.modelo.Tarea;
import aula.tareas.service.ITareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * API REST de tareas guardadas en la tabla tareas_jdbc con JdbcTemplate, en {@code /api/jdbc/tareas}.
 * Traduce el Optional/boolean del servicio a 200, 201, 204 o 404; el 400 lo da Spring con {@code @Valid}.
 *
 * @author AlejandroDonGar
 */
@RestController
@RequestMapping("/api/jdbc/tareas")
@Tag(name = "JDBC", description = "CRUD de tareas sobre la tabla tareas_jdbc con JdbcTemplate")
public class TareaControllerJdbc {
    private final ITareaService servicio;

    public TareaControllerJdbc(@Qualifier("tareaServiceJdbc") ITareaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar las tareas")
    @ApiResponses(@ApiResponse(responseCode = "200", description = "Lista de tareas (vacía si no hay ninguna)"))
    public List<TareaResponse> listar() {
        return servicio.listar().stream().map(TareaMapperApi::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una tarea por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarea encontrada"),
            @ApiResponse(responseCode = "404", description = "No existe ninguna tarea con ese ID", content = @Content)
    })
    public ResponseEntity<TareaResponse> buscar(@PathVariable long id) {
        // Optional vacío = el ID no existe → 404
        return servicio.buscar(id)
                .map(tarea -> ResponseEntity.ok(TareaMapperApi.toResponse(tarea)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear una tarea")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Tarea creada; la cabecera Location apunta a ella"),
            @ApiResponse(responseCode = "400", description = "Título vacío o en blanco", content = @Content)
    })
    public ResponseEntity<TareaResponse> crear(@Valid @RequestBody TareaRequest request) {
        Tarea creada = servicio.crear(request);
        // Location = la URL de esta petición + /{id} de la tarea creada
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creada.identificador())
                .toUri();
        return ResponseEntity.created(location).body(TareaMapperApi.toResponse(creada));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cambiar el título de una tarea")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarea actualizada"),
            @ApiResponse(responseCode = "400", description = "Título vacío o en blanco", content = @Content),
            @ApiResponse(responseCode = "404", description = "No existe ninguna tarea con ese ID", content = @Content)
    })
    public ResponseEntity<TareaResponse> actualizar(@PathVariable long id, @Valid @RequestBody TareaRequest request) {
        return servicio.actualizar(id, request)
                .map(tarea -> ResponseEntity.ok(TareaMapperApi.toResponse(tarea)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una tarea")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Tarea eliminada (sin cuerpo)"),
            @ApiResponse(responseCode = "404", description = "No existe ninguna tarea con ese ID")
    })
    public ResponseEntity<Void> eliminar(@PathVariable long id) {
        if (servicio.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
