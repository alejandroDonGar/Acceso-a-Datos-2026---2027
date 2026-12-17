package aula.juegos.comprobador;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aula.juegos.dto.JuegoRequest;
import aula.juegos.dto.JuegoResponse;
import aula.juegos.dto.ResenaRequest;
import aula.juegos.dto.ResenaResponse;
import aula.juegos.mapper.JuegoMapper;
import aula.juegos.mapper.ResenaMapper;
import aula.juegos.modelo.Juego;
import aula.juegos.modelo.Resena;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/** Ejecuta: mvn test -Dtest=ComprobarMappers  (09.1.3, sin arrancar Spring) */
class ComprobarMappers {
    private int total;
    private int superadas;

    @Test
    void comprobarMappers() {
        System.out.println();
        System.out.println("=== COMPROBADOR LECCIÓN 09 · mappers (09.1.3) ===");

        comprobar("JuegoMapper.aDominio crea un juego sin id y sin espacios en los extremos",
                "Es el ejemplo resuelto: no deberías haberlo cambiado.",
                () -> {
                    Juego juego = JuegoMapper.aDominio(new JuegoRequest("  Torre  ", "Puzle", new BigDecimal("4.99"), "Lumen Games"));
                    verdad(juego.getId() == null && juego.getTitulo().equals("Torre"), "id o título no esperados");
                });

        comprobar("JuegoMapper.aRespuesta copia los cinco datos",
                "Es el ejemplo resuelto: no deberías haberlo cambiado.",
                () -> {
                    JuegoResponse r = JuegoMapper.aRespuesta(new Juego(7L, "Torre", "Puzle", new BigDecimal("4.99"), "Lumen Games"));
                    verdad(r.id() == 7 && r.desarrolladora().equals("Lumen Games"), "datos no esperados");
                });

        comprobar("TODO 1 · ResenaMapper.aDominio crea la reseña sin id, con el juegoId y el autor sin espacios",
                "Copia la forma de JuegoMapper.aDominio: new Resena(null, juegoId, autor.strip(), puntuacion, comentario).",
                () -> {
                    Resena resena = ResenaMapper.aDominio(3, new ResenaRequest("  Marta ", 5, " Muy bueno "));
                    verdad(resena.getId() == null && resena.getJuegoId() == 3 && resena.getAutor().equals("Marta")
                            && resena.getComentario().equals("Muy bueno"), "id, juegoId, autor o comentario no esperados");
                });

        comprobar("TODO 1 · un comentario que llega a null se guarda como texto vacío",
                "Antes de llamar a strip(), comprueba si peticion.comentario() es null.",
                () -> verdad(ResenaMapper.aDominio(3, new ResenaRequest("Marta", 4, null)).getComentario().equals(""),
                        "el comentario no es \"\""));

        comprobar("TODO 2 · ResenaMapper.aRespuesta copia los cinco datos",
                "Copia la forma de JuegoMapper.aRespuesta usando los getters de Resena.",
                () -> {
                    ResenaResponse r = ResenaMapper.aRespuesta(new Resena(9L, 3, "Marta", 5, "Muy bueno"));
                    verdad(r.id() == 9 && r.juegoId() == 3 && r.autor().equals("Marta") && r.puntuacion() == 5
                            && r.comentario().equals("Muy bueno"), "algún dato no coincide");
                });

        System.out.println("PRUEBAS SUPERADAS: " + superadas + " / " + total);
        System.out.println();
        assertEquals(total, superadas, "Hay comprobaciones en [FALLO]: lee las pistas de arriba.");
    }

    private void comprobar(String que, String pista, Runnable comprobacion) {
        total++;
        try {
            comprobacion.run();
            superadas++;
            System.out.println("[ OK ]   " + que);
        } catch (Throwable error) {
            System.out.println("[FALLO]  " + que);
            System.out.println("         Pista: " + pista);
            System.out.println("         Detalle: " + String.valueOf(error.getMessage()).lines().findFirst().orElse(""));
        }
    }

    private static void verdad(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
