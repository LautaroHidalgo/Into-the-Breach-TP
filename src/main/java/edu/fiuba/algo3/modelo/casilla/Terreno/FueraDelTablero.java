package edu.fiuba.algo3.modelo.casilla.Terreno;

import edu.fiuba.algo3.modelo.casilla.Transitibilidad.*;

public class FueraDelTablero extends Terreno {

    public FueraDelTablero() {
        super(new TransitabilidadNula());
    }
}
