package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;

public class Agua extends TerrenoTransitable {

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.terminarEnAgua();
    }

    @Override
    public boolean permiteAtacar(Unidad unidad) {
        return unidad.puedeAtacarDesdeElAgua();
    }

    @Override
    public boolean esSeguroPara(Desplazamiento desplazamiento) {
        return desplazamiento.esInmuneAPeligrosDeTerreno();
    }
}