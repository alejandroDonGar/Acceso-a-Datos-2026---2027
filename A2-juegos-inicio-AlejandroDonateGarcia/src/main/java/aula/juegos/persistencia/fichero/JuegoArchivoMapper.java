package aula.juegos.persistencia.fichero;

import aula.juegos.modelo.Juego;
import java.util.List;

/** Traduce entre JuegoArchivo (lo que hay en el fichero JSON o XML) y Juego. Sirve para los dos formatos. */
public final class JuegoArchivoMapper {

    private JuegoArchivoMapper() {
    }

    public static Juego aDominio(JuegoArchivo archivo) {
        return new Juego(archivo.id(), archivo.titulo(), archivo.genero(), archivo.precio(), archivo.desarrolladora());
    }

    public static JuegoArchivo aArchivo(Juego juego) {
        return new JuegoArchivo(juego.getId(), juego.getTitulo(), juego.getGenero(), juego.getPrecio(), juego.getDesarrolladora());
    }

    public static List<Juego> aDominios(List<JuegoArchivo> archivos) {
        return archivos.stream().map(JuegoArchivoMapper::aDominio).toList();
    }

    public static List<JuegoArchivo> aArchivos(List<Juego> juegos) {
        return juegos.stream().map(JuegoArchivoMapper::aArchivo).toList();
    }
}
