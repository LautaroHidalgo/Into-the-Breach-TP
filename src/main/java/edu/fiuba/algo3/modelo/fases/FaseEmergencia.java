package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import java.util.Map;
import java.io.IOException;

public class FaseEmergencia {

    private final LectorEmergencias lector;
    private final GeneradorVeks generador;

    public FaseEmergencia(LectorEmergencias lector) {
        this.lector = lector;
        this.generador = new GeneradorVeks();
    }

    public void spawnearVeks(Tablero tablero, String ruta)
            throws IOException {

        Map<Posicion, String> puntosDeSpawn = lector.leer(ruta);

        for (Posicion posicion : puntosDeSpawn.keySet()) {

            String tipo = puntosDeSpawn.get(posicion);
            Vek vek = generador.generar(tipo);

            tablero.emergerUnidad(posicion, vek);
        }
    }
}