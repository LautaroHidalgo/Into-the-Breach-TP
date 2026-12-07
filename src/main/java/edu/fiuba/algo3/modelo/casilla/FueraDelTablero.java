package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;

public class FueraDelTablero extends Terreno {

    @Override
    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
    }

    @Override
    public boolean permiteSobrevolar() {
        return false;
    }
}