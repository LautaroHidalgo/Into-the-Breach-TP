package edu.fiuba.algo3.modelo.casilla.terrenos;

import edu.fiuba.algo3.modelo.casilla.transitabilidad.TransitabilidadLibre;

public class Suelo extends Terreno {
    public Suelo() {
        super(new TransitabilidadLibre());
    }

    @Override public String nombre() { return "Suelo"; }
}
