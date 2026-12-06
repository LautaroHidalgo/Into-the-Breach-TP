package edu.fiuba.algo3.modelo.partida;

class EnFaseVek extends EstadoPartida {

    @Override
    EstadoPartida avanzar(Partida partida) {
        partida.ejecutarFaseVek();
        return new EnFaseDelJugador();
    }
}
