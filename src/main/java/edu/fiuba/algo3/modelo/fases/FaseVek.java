package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FaseVek {

    private final IAVek ia = new IAVek();
    private final Set<Posicion> ataquesAnunciados = new HashSet<>();
    private final Set<Posicion> emergenciasAnunciadas = new HashSet<>();

    // recibe la lista de Veks en vez de un Map<Vek, Posicion> armado desde afuera.
    // La posición de cada Vek se le pide al tablero así no queda desactualizada
    // si lo empujaron (en una partida de varios turnos el Map quedaba viejo). Además la lista
    // mantiene el orden, y con él el orden de los anuncios.
    public void ejecutar(Tablero tablero, Turno turno, List<Vek> veks, Map<Posicion, String> proximasEmergencias) {

        ataquesAnunciados.clear();
        emergenciasAnunciadas.clear();
        
        for (Vek vek : veks) {
            if (vek.estaViva()) {
                ia.actuar(vek, tablero.posicionDe(vek), tablero, turno);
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