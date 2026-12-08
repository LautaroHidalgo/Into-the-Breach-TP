package edu.fiuba.algo3.modelo.casilla.Transitibilidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class TransitabilidadObstaculo implements Transitabilidad {

    public boolean esTransitablePorUnidadTerrestre() {
        return false;
    }

    public boolean esTransitablePorUnidadVoladora() {
        return true;
    }

    public boolean permiteFinalizarMovimientoMech(){
        return false;
    }

    public boolean permiteFinalizarMovimientoVekTerrestre(){
        return false;
    }

    public boolean permiteFinalizarMovimientoVolador() {
        return false;
    }

    public boolean bloqueaDisparos() {
        return true;
    }

    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        empujada.recibirDanioPorColision();
    }
}