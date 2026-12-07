package edu.fiuba.algo3.modelo.partida;

class EnFaseDeResolucion extends EstadoPartida {

    @Override
    EstadoPartida avanzar(Partida partida) {
        return partida.resolverAtaques().estadoDespuesDeLaResolucion();
    }
}
