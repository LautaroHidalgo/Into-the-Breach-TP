package edu.fiuba.algo3.modelo.armas;


import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class Puno extends AtaqueAdyacente {

    private static final int DANIO = 2;

    public Puno() {
        super(DANIO);
    }

    @Override
    protected void aplicarEfectoSobre(Tablero tablero, Posicion objetivo, Direccion direccion) {
        tablero.empujarUnidad(objetivo, direccion);
    }
}
