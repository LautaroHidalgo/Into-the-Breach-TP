package edu.fiuba.algo3.modelo.casilla.transitabilidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class TransitabilidadLibre implements Transitabilidad {
    
    public boolean esTransitablePorUnidadTerrestre() {
        return true;
    }
    
    public boolean esTransitablePorUnidadVoladora() {
        return true;
    }
    
    public boolean permiteFinalizarMovimientoMech(){
        return true;
    }

    public boolean permiteFinalizarMovimientoVekTerrestre(){
        return true;
    }
    
    public boolean permiteFinalizarMovimientoVolador() {
        return true;
    }
    
    public boolean bloqueaDisparos() {
        return false;
    }
    
    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        origen.liberar();
        destino.recibirUnidadQueLlega(empujada);
    }
}