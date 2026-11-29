package aula.tareas.repository;

import aula.tareas.modelo.Tarea;

import java.util.List;
import java.util.Optional;

/**
 * CRUD compartido por los formatos de fichero, con lectura del fichero en cada operación.
 * Las subclases solo saben leer ({@code readAll}) y escribir ({@code writeAll}) la lista entera.
 *
 * @author AlejandroDonGar
 */
abstract class RepositorioTareaFichero implements ITareaRepository {
    // readAll debe devolver una lista modificable
    abstract List<Tarea> readAll();
    abstract void writeAll(List<Tarea> tareas);

    @Override
    public synchronized List<Tarea> findAll() {
        return readAll();
    }

    @Override
    public synchronized Optional<Tarea> findById(long id) {
        return readAll().stream()
                .filter(tarea -> tarea.identificador() == id)
                .findFirst();
    }

    @Override
    public synchronized Tarea create(Tarea tarea) {
        List<Tarea> tareas = readAll();
        // id nuevo = el mayor guardado + 1 (1 si el fichero está vacío)
        long siguiente = tareas.stream().mapToLong(Tarea::identificador).max().orElse(0) + 1;
        Tarea nueva = new Tarea(siguiente, tarea.nombre());
        tareas.add(nueva);
        writeAll(tareas);
        return nueva;
    }

    @Override
    public synchronized Optional<Tarea> update(Tarea tarea) {
        List<Tarea> tareas = readAll();
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).identificador().equals(tarea.identificador())) {
                tareas.set(i, tarea);
                writeAll(tareas);
                return Optional.of(tarea);
            }
        }
        return Optional.empty(); // no existe
    }

    @Override
    public synchronized boolean delete(long id) {
        List<Tarea> tareas = readAll();
        boolean borrada = tareas.removeIf(tarea -> tarea.identificador() == id);
        if (borrada) {
            writeAll(tareas);
        }
        return borrada;
    }
}
