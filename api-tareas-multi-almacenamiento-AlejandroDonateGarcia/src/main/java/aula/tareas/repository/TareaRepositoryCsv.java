package aula.tareas.repository;

import aula.tareas.entity.TareaEntityCsv;
import aula.tareas.mapper.TareaMapperCsv;
import aula.tareas.modelo.Tarea;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio de tareas sobre data/tarea.csv (cabecera {@code id,titulo}) con Commons CSV.
 * Cada operación lee la lista entera y, si cambia algo, la vuelve a escribir con {@code saveAll}.
 *
 * @author AlejandroDonGar
 */
@Repository
@Qualifier("tareaRepositoryCsv")
public class TareaRepositoryCsv implements ITareaRepository {
    private final Path path;

    public TareaRepositoryCsv() {
        this(Path.of("data", "tarea.csv"));
    }

    public TareaRepositoryCsv(Path path) {
        this.path = path;
    }

    private static final CSVFormat ENTRADA = CSVFormat.DEFAULT.builder()
            .setHeader().setSkipHeaderRecord(true).get();
    private static final CSVFormat SALIDA = CSVFormat.DEFAULT.builder()
            .setHeader("id", "titulo").get();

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

    // Lee el CSV por el nombre de las columnas de la cabecera
    private List<Tarea> leer() {
        List<Tarea> tareas = new ArrayList<>();
        if (!Files.exists(path)) {
            return tareas;
        }
        try (Reader reader = Files.newBufferedReader(path);
             CSVParser parser = ENTRADA.parse(reader)) {
            for (CSVRecord registro : parser) {
                TareaEntityCsv entity = new TareaEntityCsv(Long.parseLong(registro.get("id")), registro.get("titulo"));
                tareas.add(TareaMapperCsv.toDomain(entity));
            }
            return tareas;
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer " + path, e);
        }
    }

    private void saveAll(List<Tarea> tareas) {
        // SALIDA escribe primero la cabecera id,titulo y luego una línea por tarea
        try (Writer writer = Files.newBufferedWriter(path);
             CSVPrinter printer = SALIDA.print(writer)) {
            for (Tarea tarea : tareas) {
                TareaEntityCsv entity = TareaMapperCsv.toEntity(tarea);
                printer.printRecord(entity.getIdTarea(), entity.getNombreTarea());
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo escribir " + path, e);
        }
    }
}
