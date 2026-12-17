package aula.juegos.comprobador;

import org.springframework.test.context.ActiveProfiles;

/** Ejecuta: mvn test -Dtest=ComprobarMemoria  (09.1: pasa desde el principio) */
@ActiveProfiles("memoria")
class ComprobarMemoria extends ContratoJuegos {

    @Override
    protected void vaciar() throws Exception {
        // Se borran los tres juegos de ejemplo a través de la propia API
        for (int id = 1; id <= 3; id++) {
            mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete(API + "/" + id));
        }
    }

    @Override
    protected boolean estaGuardado(String texto) {
        return true;   // En memoria no hay fichero ni tabla que mirar
    }

    @Override
    protected String nombre() {
        return "memoria (punto de partida)";
    }
}
