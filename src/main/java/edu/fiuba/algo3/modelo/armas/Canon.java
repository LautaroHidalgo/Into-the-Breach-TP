package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class Canon extends DisparoDirecto {

    private static final int DANIO = 1;

    public Canon() {
        super(DANIO);
    }

    @Override
    protected void aplicarEfectoSobre(Tablero tablero, Posicion impacto, Direccion direcccion) {
        tablero.empujarUnidad(impacto, direcccion);
    }
}
