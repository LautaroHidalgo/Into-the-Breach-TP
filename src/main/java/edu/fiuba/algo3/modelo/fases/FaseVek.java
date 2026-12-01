package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import java.util.Map;

public class FaseVek {

    private final IAVek ia = new IAVek();

    public void ejecutar(Tablero tablero, Turno turno, Map<Vek, Posicion> veks, Map<Posicion, String> proximasEmergencias) {
        for (Vek vek : veks.keySet()) {
            if (vek.estaViva()) {
                ia.actuar(vek, veks.get(vek), tablero, turno);
            }
        }
        turno.anunciarEmergencias(proximasEmergencias);
    }
}