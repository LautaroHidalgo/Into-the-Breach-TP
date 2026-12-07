package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;

public class Acido extends TerrenoTransitable {

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.terminarEnAcido();
    }

    @Override
    public boolean esSeguroPara(Desplazamiento desplazamiento) {
        return desplazamiento.esInmuneAPeligrosDeTerreno();
    }
}