package edu.fiuba.algo3.modelo.casilla.terrenos;

import edu.fiuba.algo3.modelo.casilla.transitabilidad.TransitabilidadPeligrosa;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Acido extends Terreno {

    public Acido() {
        super(new TransitabilidadPeligrosa());
    }

    @Override public String nombre() { return "Acido"; }

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.terminarEnAcido();
    }
}