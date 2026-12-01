package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FaseVek {

    private final IAVek ia = new IAVek();
    private final Set<Posicion> ataquesAnunciados = new HashSet<>();
    private final Set<Posicion> emergenciasAnunciadas = new HashSet<>();

    public void ejecutar(Tablero tablero, Turno turno, Map<Vek, Posicion> veks, Map<Posicion, String> proximasEmergencias) {

        ataquesAnunciados.clear();
        emergenciasAnunciadas.clear();
        
        for (Vek vek : veks.keySet()) {
            if (vek.estaViva()) {
                ia.actuar(vek, veks.get(vek), tablero, turno);
            }
        }
        emergenciasAnunciadas.addAll(proximasEmergencias.keySet());
    }
    
    public Set<Posicion> posicionesAtaquesAnunciados() {
        return Set.copyOf(ataquesAnunciados);
    }

    public Set<Posicion> posicionesEmergenciasAnunciadas() {
        return Set.copyOf(emergenciasAnunciadas);
    }
}