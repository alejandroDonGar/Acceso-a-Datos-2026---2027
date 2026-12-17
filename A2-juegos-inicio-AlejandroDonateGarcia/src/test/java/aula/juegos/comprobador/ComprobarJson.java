package aula.juegos.comprobador;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

/** Ejecuta: mvn test -Dtest=ComprobarJson */
@ActiveProfiles("json")
@TestPropertySource(properties = "repository.juegos.path=target/comprobador/juegos.json")
class ComprobarJson extends ContratoJuegos {
    private static final Path FICHERO = Path.of("target/comprobador/juegos.json");

    static {
        // El repositorio lee el fichero al crearse: se borra antes de que Spring lo cree
        try {
            Files.deleteIfExists(FICHERO);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    protected void vaciar() {
        // Nada que hacer: el fichero se ha borrado antes de arrancar
    }

    @Override
    protected boolean estaGuardado(String texto) throws Exception {
        return Files.exists(FICHERO) && Files.readString(FICHERO).contains(texto);
    }

    @Override
    protected String nombre() {
        return "JSON";
    }
}
