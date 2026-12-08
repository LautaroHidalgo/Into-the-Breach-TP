package edu.fiuba.algo3.modelo.unidades.mech;

import edu.fiuba.algo3.modelo.armas.Artilleria;

public class MechArtilleria extends Mech{

    private static final int VIDA = 2;
    private static final int MOVIMIENTO = 3;

    public MechArtilleria() {
        super(VIDA, MOVIMIENTO, new Artilleria());
    }
    @Override public String nombre() { return "MechArtilleria"; }
}
