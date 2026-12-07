package edu.fiuba.algo3.modelo.unidades.desplazamiento;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Terrestre implements Desplazamiento {

    @Override
    public void terminarEnAcido(Unidad unidad) {
        unidad.recibirContaminacion();
    }

    @Override
    public void terminarEnAgua(Unidad unidad) {
        unidad.caerAlAgua();
    }

    @Override
    public boolean puedeAtacarDesdeElAgua() {
        return false;
    }

    @Override
    public boolean puedeAtravesar(Casilla casilla) {
        return casilla.esLibreYTransitable();
    }

    @Override
    public boolean esInmuneAPeligrosDeTerreno() {
        return false;
    }
}