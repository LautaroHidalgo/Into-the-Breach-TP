package edu.fiuba.algo3.modelo.partida;

//Cada resultado sabe qué fase sigue después de la resolución
//si la partida sigue viene la Emergencia si termino no hay más fases.
public enum ResultadoPartida {
    EN_CURSO {
        @Override
        EstadoPartida estadoDespuesDeLaResolucion() {
            return new EnEmergencia();
        }
    },
    VICTORIA {
        @Override
        EstadoPartida estadoDespuesDeLaResolucion() {
            return new PartidaTerminada();
        }
    },
    DERROTA {
        @Override
        EstadoPartida estadoDespuesDeLaResolucion() {
            return new PartidaTerminada();
        }
    };

    abstract EstadoPartida estadoDespuesDeLaResolucion();
}
