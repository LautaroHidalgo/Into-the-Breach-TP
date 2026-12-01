package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class Golpe extends AtaqueAdyacente {

    public Golpe(int danio) {
        super(danio);
    }

    @Override
    protected void aplicarEfectoSobre(Tablero tablero, Posicion objetivo, Direccion direccion){
        // sin efecto adicional, no empuja ni contamina
    }
}
