package edu.fiuba.algo3.modelo.partida;


class EnEmergencia extends EstadoPartida {

    @Override
    EstadoPartida avanzar(Partida partida) {
        partida.ejecutarEmergencia();
        return new EnFaseVek();
    }
}

