package aula.tareas.repository;

import aula.tareas.entity.TareaEntityJson;
import aula.tareas.mapper.TareaMapperJson;
import aula.tareas.modelo.Tarea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio de tareas sobre data/tarea.json con Jackson. El fichero es un array de tareas;
 * si está vacío (como el inicial) se trata como una lista vacía.
 *
 * @author AlejandroDonGar
 */
@Repository
@Qualifier("tareaRepositoryJson")
public class TareaRepositoryJson implements ITareaRepository {
    private final Path path;
    private final JsonMapper mapper;

    @Autowired
    public TareaRepositoryJson(JsonMapper mapper) {
        this(Path.of("data", "tarea.json"), mapper);
    }

    public TareaRepositoryJson(Path path, JsonMapper mapper) {
        this.path = path;
        this.mapper = mapper;
    }

    @Override
    public synchronized List<Tarea> findAll() {
        return leer();
    }

    @Override
    public synchronized Optional<Tarea> findById(long id) {
        return leer().stream()
                .filter(tarea -> tarea.identificador() == id)
                .findFirst();
    }

    @Override
    public synchronized Tarea create(Tarea tarea) {
        List<Tarea> tareas = leer();
        // id nuevo = el mayor guardado + 1 (1 si el fichero está vacío)
        long siguiente = tareas.stream().mapToLong(Tarea::identificador).max().orElse(0) + 1;
        Tarea nueva = new Tarea(siguiente, tarea.nombre());
        tareas.add(nueva);
        saveAll(tareas);
        return nueva;
    }

    @Override
    public synchronized Optional<Tarea> update(Tarea tarea) {
        List<Tarea> tareas = leer();
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).identificador().equals(tarea.identificador())) {
                tareas.set(i, tarea);
                saveAll(tareas);
                return Optional.of(tarea);
            }
        }
        return Optional.empty(); // no existe
    }

    @Override
    public synchronized boolean delete(long id) {
        List<Tarea> tareas = leer();
        boolean borrada = tareas.removeIf(tarea -> tarea.identificador() == id);
        if (borrada) {
            saveAll(tareas);
        }
        return borrada;
    }

    private List<Tarea> leer() {
        File fichero = path.toFile();
        List<Tarea> tareas = new ArrayList<>();
        // length() == 0 cubre el fichero inicial vacío (Jackson fallaría al leerlo)
        if (!fichero.exists() || fichero.length() == 0) {
            return tareas;
        }
        // TypeReference le dice a Jackson que es una List<TareaEntityJson> y no una lista de mapas.
        // En Jackson 3 los errores son JacksonException (no comprobada): no hace falta try/catch.
        List<TareaEntityJson> entities = mapper.readValue(fichero, new TypeReference<List<TareaEntityJson>>() {});
        for (TareaEntityJson entity : entities) {
            tareas.add(TareaMapperJson.toDomain(entity));
        }
        return tareas;
    }

    private void saveAll(List<Tarea> tareas) {
        List<TareaEntityJson> entities = new ArrayList<>();
        for (Tarea tarea : tareas) {
            entities.add(TareaMapperJson.toEntity(tarea));
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), entities);
    }
}
