package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public abstract class AtaqueAdyacente extends Arma {

    private static final int DISTANCIA = 1;

    public AtaqueAdyacente(int danio) {
        super(danio);
    }

    @Override
    protected boolean alcanza(Posicion origen, Posicion objetivo){
        return origen.distanciaACelda(objetivo) == DISTANCIA;
    }

    @Override
    protected final void disparar(Tablero tablero, Posicion origen, Posicion objetivo, Direccion direccion) {
        tablero.atacar(objetivo, danio);
        aplicarEfectoSobre(tablero, objetivo, direccion);
    }

    protected abstract void aplicarEfectoSobre(Tablero tablero, Posicion objetivo, Direccion direccion);
}
