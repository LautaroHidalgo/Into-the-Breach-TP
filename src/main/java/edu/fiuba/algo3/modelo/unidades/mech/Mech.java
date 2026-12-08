package edu.fiuba.algo3.modelo.unidades.mech;

import java.util.List;
import edu.fiuba.algo3.modelo.armas.Arma;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.unidades.UnidadDeCombate;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Terrestre;

public abstract class Mech extends UnidadDeCombate {

    protected Mech(int vida, int movimiento, Arma arma) {
        super(vida, movimiento, arma, new Terrestre());
    }

    @Override
    public void verificarControlablePorJugador() {
    }

    @Override
    public void agregarPosicionDeMech(Posicion posicion, List<Posicion> posiciones) {
        if (estaViva()) {
            posiciones.add(posicion);
        }
    }
}