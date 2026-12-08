package edu.fiuba.algo3.modelo.unidades.desplazamiento;

import edu.fiuba.algo3.modelo.casilla.Terreno.Terreno;

public class TerrestreVek extends Terrestre {

    @Override
    public boolean puedePosicionarse(Terreno terreno) {
        return terreno.permiteFinalizarMovimientoVekTerrestre();
    }
}