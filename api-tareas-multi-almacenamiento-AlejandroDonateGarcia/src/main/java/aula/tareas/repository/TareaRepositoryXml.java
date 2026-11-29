package aula.tareas.repository;

import aula.tareas.entity.TareaEntityXml;
import aula.tareas.mapper.TareaMapperXml;
import aula.tareas.modelo.Tarea;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import com.fasterxml.jackson.annotation.JsonRootName;
import tools.jackson.dataformat.xml.XmlMapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio de tareas sobre data/tarea.xml con Jackson {@code XmlMapper}. El CRUD lo hereda
 * de {@link RepositorioTareaFichero}; aquí solo se lee y se escribe el documento entero.
 *
 * @author AlejandroDonGar
 */
@Repository
@Qualifier("tareaRepositoryXml")
public class TareaRepositoryXml extends RepositorioTareaFichero {
    private final Path path;
    private final XmlMapper mapper = XmlMapper.builder()
            .defaultUseWrapper(false)
            .build();

    public TareaRepositoryXml() {
        this(Path.of("data", "tarea.xml"));
    }

    public TareaRepositoryXml(Path path) {
        this.path = path;
    }

    // Clase contenedora: <tareas><tarea>…</tarea><tarea>…</tarea></tareas>
    @JsonRootName("tareas")
    public static class DocumentoXml {
        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "tarea")
        private List<TareaEntityXml> tareas;

        public DocumentoXml() {}

        public DocumentoXml(List<TareaEntityXml> tareas) {
            this.tareas = tareas;
        }

        public List<TareaEntityXml> getTareas() {
            return tareas;
        }

        public void setTareas(List<TareaEntityXml> tareas) {
            this.tareas = tareas;
        }
    }

    @Override
    List<Tarea> readAll() {
        File fichero = path.toFile();
        List<Tarea> tareas = new ArrayList<>();
        // el fichero no existe hasta la primera alta
        if (!fichero.exists() || fichero.length() == 0) {
            return tareas;
        }
        DocumentoXml documento = mapper.readValue(fichero, DocumentoXml.class);
        // <tareas/> sin hijos deja la lista a null
        if (documento.getTareas() != null) {
            for (TareaEntityXml entity : documento.getTareas()) {
                tareas.add(TareaMapperXml.toDomain(entity));
            }
        }
        return tareas;
    }

    @Override
    void writeAll(List<Tarea> tareas) {
        List<TareaEntityXml> entities = new ArrayList<>();
        for (Tarea tarea : tareas) {
            entities.add(TareaMapperXml.toEntity(tarea));
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), new DocumentoXml(entities));
    }
}
