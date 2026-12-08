package edu.fiuba.algo3.modelo.casilla.terrenos;

import edu.fiuba.algo3.modelo.casilla.transitabilidad.*;

/**
 * Montania
 */
public class Montania extends Terreno{
    public Montania() {
        super(new TransitabilidadObstaculo());
    }

    @Override public String nombre() { return "Montania"; }
}
