package edu.fiuba.algo3.modelo.casilla.Terreno;

import edu.fiuba.algo3.modelo.casilla.Transitibilidad.TransitabilidadLibre;

public class Suelo extends Terreno {
    public Suelo() {
        super(new TransitabilidadLibre());
    }
}
