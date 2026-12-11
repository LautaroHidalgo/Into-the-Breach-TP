package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;


// por defecto ninguna acción del jugador está permitida, solo EnFaseDelJugador
abstract class EstadoPartida {

    abstract EstadoPartida avanzar(Partida partida);

    void moverUnidad(Partida partida, Posicion origen, Posicion destino) {
        throw new AccionNoPermitidaException("Solo se puede mover en la Fase del Jugador");
    }

    void atacar(Partida partida, Posicion origen, Posicion objetivo) {
        throw new AccionNoPermitidaException("Solo se puede atacar en la Fase del Jugador");
    }

    void deshacerMovimiento(Partida partida, Posicion posicionActual) {
        throw new AccionNoPermitidaException("Solo se puede deshacer en la Fase del Jugador");
    }

    boolean deshacerDisponible(Partida partida) {
        return false;
    }

    boolean puedeDeshacerMovimientoEn(Partida partida, Posicion posicion) {
        return false;
    }
}
