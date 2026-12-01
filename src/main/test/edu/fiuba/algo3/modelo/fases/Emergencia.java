package edu.fiuba.algo3.modelo.fases;


import edu.fiuba.algo3.modelo.tablero.*;


public class Emergencia {
    private GeneradorVeks generador;

    public Emergencia(){
        this.generador = new GeneradorVeks();
    }

    public void spawnearVeks(Tablero tablero) throws Exception {
        generador.spawnearVeks(tablero);
    }

}
