package edu.fiuba.algo3.modelo.casilla.transitabilidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public interface Transitabilidad {

    boolean esTransitablePorUnidadTerrestre();

    boolean esTransitablePorUnidadVoladora();

    public boolean permiteFinalizarMovimientoMech();

    public boolean permiteFinalizarMovimientoVekTerrestre();

    boolean permiteFinalizarMovimientoVolador();

    boolean bloqueaDisparos();

    void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino);
}