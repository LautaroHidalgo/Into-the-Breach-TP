package edu.fiuba.algo3.modelo.casilla.Terreno;

import edu.fiuba.algo3.modelo.casilla.Transitibilidad.TransitabilidadPeligrosa;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Acido extends Terreno {

    public Acido() {
        super(new TransitabilidadPeligrosa());
    }

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.terminarEnAcido();
    }
}