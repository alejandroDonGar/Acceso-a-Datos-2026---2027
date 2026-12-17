package aula.juegos.persistencia.jpa;

import aula.juegos.modelo.Resena;

public final class ResenaEntityMapper {

    private ResenaEntityMapper() {
    }

    public static Resena aDominio(ResenaEntity entidad) {
        return new Resena(entidad.getId(), entidad.getJuego().getId(), entidad.getAutor(),
                entidad.getPuntuacion(), entidad.getComentario());
    }

    public static ResenaEntity aEntidadNueva(Resena resena, JuegoEntity juego) {
        return new ResenaEntity(juego, resena.getAutor(), resena.getPuntuacion(), resena.getComentario());
    }
}
