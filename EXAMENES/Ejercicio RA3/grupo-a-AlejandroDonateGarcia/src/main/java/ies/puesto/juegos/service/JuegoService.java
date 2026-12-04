package ies.puesto.juegos.service;

import ies.puesto.juegos.mapper.JuegoDominioMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JuegoService implements IJuegoService {

    private final IJuegoRepository repo;

    public JuegoService(IJuegoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        return repo.buscarPorId(id);
    }

    @Override
    public Juego insertar(DatosJuego datos) {
        long juego = repo.insertar(datos);
        return JuegoDominioMapper.aJuego(juego, datos);
    }

    @Override
    public boolean eliminar(long id) {
        return repo.eliminar(id);
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        return repo.buscarPorCategoriaYDuracion(categoria, maxMinutos);
    }

    @Override
    public Optional<Juego> buscarMasLargoParaGrupo(int jugadores, int presupuestoCentimos) {
        return repo.buscarMasLargoParaGrupo(jugadores, presupuestoCentimos);
    }
}
