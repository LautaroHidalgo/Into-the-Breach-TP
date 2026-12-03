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

    // Valida el estado del turno y la casilla por ejemplo el Agua antes de disparar
    // recién después de disparar se registra el ataque.
    @Override
    public void atacar(Posicion origen, Posicion objetivo, Tablero tablero) {
        verificarQuePuedeAtacar();
        tablero.verificarQueSePuedeAtacarDesde(origen);
        arma.atacar(tablero, origen, objetivo);
        registrarAtaque();
    }

    public boolean puedeAtacarDesde(Posicion origen, Posicion posicion, Posicion objetivo, Tablero tablero) {
        return arma.alcanza(posicion, objetivo); // el alcance se mide desde la casilla a la que se moveria
    }
}
