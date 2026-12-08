package edu.fiuba.algo3.modelo.casilla.Terreno;

import edu.fiuba.algo3.modelo.casilla.Transitibilidad.*;

/**
 * Montania
 */
public class Montania extends Terreno{
    public Montania() {
        super(new TransitabilidadObstaculo());
    }
}
