package aula.juegos.persistencia.fichero;

import aula.juegos.modelo.Juego;
import java.util.List;

/** En un fichero nadie genera los id: se calcula el siguiente a partir del mayor. */
final class Identificadores {

    private Identificadores() {
    }

    static long siguiente(List<Juego> juegos) {
        return juegos.stream().mapToLong(Juego::getId).max().orElse(0) + 1;
    }
}
