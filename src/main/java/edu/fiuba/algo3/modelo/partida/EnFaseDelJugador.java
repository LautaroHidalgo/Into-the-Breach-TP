package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.tablero.Posicion;

class EnFaseDelJugador extends EstadoPartida {

    @Override
    EstadoPartida avanzar(Partida partida) {
        return new EnFaseDeResolucion();
    }

    @Override
    void moverUnidad(Partida partida, Posicion origen, Posicion destino) {
        partida.moverEnElTurno(origen, destino);
    }

    @Override
    void atacar(Partida partida, Posicion origen, Posicion objetivo) {
        partida.atacarEnElTurno(origen, objetivo);
    }

    @Override
    void deshacerMovimiento(Partida partida, Posicion posicionActual) {
        partida.deshacerEnElTurno(posicionActual);
    }

    @Override
    boolean deshacerDisponible(Partida partida) {
        return partida.deshacerDisponibleEnElTurno();
    }

    @Override
    boolean puedeDeshacerMovimientoEn(Partida partida, Posicion posicion) {
        return partida.puedeDeshacerEnElTurno(posicion);
    }
}