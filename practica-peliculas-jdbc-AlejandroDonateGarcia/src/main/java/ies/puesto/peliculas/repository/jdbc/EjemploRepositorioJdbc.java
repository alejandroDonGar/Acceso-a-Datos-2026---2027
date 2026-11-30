package ies.puesto.peliculas.repository.jdbc;

import ies.puesto.peliculas.entity.ActorEntity;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EjemploRepositorioJdbc {
    String jdbcUrl = "data/test.db";
    // String jdbcUrl = "jdbc:sqlite:ata/test.db";

    // Este:
    public EjemploRepositorioJdbc() {
        this("data/test.db");
        //Se hace algo mas aqui? Como el replace?
    }
    // O este:
    public EjemploRepositorioJdbc(String jdbcUrl) {
        String url = jdbcUrl.replace("jdbc:sqlite", "");
        Path path = Path.of(jdbcUrl);
        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public ActorEntity findById(String idActor) {
        String sql = "select * from Actor where idActor = ?";
        ActorEntity actorEntity = null;
        // try / catch:
        return actorEntity;
    }
}
