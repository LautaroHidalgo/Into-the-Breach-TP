package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.armas.Arma;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;

public abstract class UnidadDeCombate extends Unidad {

    private final Arma arma;

    protected UnidadDeCombate(int vida, int movimiento, Arma arma, Desplazamiento desplazamiento) {
        super(vida, movimiento, desplazamiento);
        this.arma = arma;
    }

    @Override
    public void atacar(Posicion origen, Posicion objetivo, Tablero tablero) {
        verificarQuePuedeAtacar();
        tablero.verificarQueSePuedeAtacarDesde(origen);
        arma.atacar(tablero, origen, objetivo);
        registrarAtaque();
    }

    public boolean puedeAtacarDesde(Tablero tablero, Posicion actual, Posicion origen, Posicion objetivo) {
        return arma.alcanceDesdePosicionHipotetica(tablero, actual, origen, objetivo);
    }

    public boolean puedeAtacarDesde(Posicion origen, Posicion posicion, Posicion objetivo, Tablero tablero) {
        return arma.alcanceDesdePosicionHipotetica(tablero, origen, posicion, objetivo);
    }
}