package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;

class PartidaTerminada extends EstadoPartida {

    @Override
    EstadoPartida avanzar(Partida partida) {
        throw new AccionNoPermitidaException("La partida termino");
    }
}
