package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.io.IOException;

public class FaseEmergencia {

    private final LectorEmergencias lector;
    private final GeneradorVeks generador;

    public FaseEmergencia(LectorEmergencias lector) {
        this.lector = lector;
        this.generador = new GeneradorVeks();
    }

    //para cuando las emergencias ya vienen cargadas el lector no se usa
    public FaseEmergencia() {
        this(ruta -> Map.of());
    }

    public void spawnearVeks(Tablero tablero, String ruta)
            throws IOException {
        hacerEmerger(tablero, lector.leer(ruta));

    }

    //hace emerger los Veks indicados y devuelve los que realmente aparecieron
    // si la casilla estaba ocupada, la emergencia se bloquea y ese Vek no entra a la partida
    public List<Vek> hacerEmerger(Tablero tablero, Map<Posicion, String> puntosDeSpawn) {
        List<Vek> emergidos = new ArrayList<Vek>();
        for (Posicion posicion : puntosDeSpawn.keySet()) {

            String tipo = puntosDeSpawn.get(posicion);
            Vek vek = generador.generar(tipo);

            tablero.emergerUnidad(posicion, vek);
            if (tablero.unidadEstaEn(vek, posicion)) {
                emergidos.add(vek);
            }
        }
        return emergidos;
    }
}