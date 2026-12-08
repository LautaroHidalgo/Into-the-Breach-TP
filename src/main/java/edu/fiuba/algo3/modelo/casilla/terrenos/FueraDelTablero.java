package edu.fiuba.algo3.modelo.casilla.terrenos;

import edu.fiuba.algo3.modelo.casilla.transitabilidad.*;

public class FueraDelTablero extends Terreno {

    public FueraDelTablero() {
        super(new TransitabilidadNula());
    }

    @Override public String nombre() { return "FueraDelTablero"; }
}
