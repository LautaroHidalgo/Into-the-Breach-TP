package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public abstract class Arma {

    protected final int danio;

    protected Arma(int danio) {
        this.danio = danio;
    }

    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!tablero.estaDentro(objetivo) || !alcanza(tablero, origen, objetivo)) {
            throw new ObjetivoInvalidoException(objetivo);
        }
        disparar(tablero, origen, objetivo);
    }

    public abstract boolean alcanza(Tablero tablero, Posicion origen, Posicion objetivo);

    public boolean alcanceDesdePosicionHipotetica(Tablero tablero, Posicion posicionActual, Posicion origenHipotetico, Posicion objetivo) {
        return alcanza(tablero, origenHipotetico, objetivo);
    }

    public Posicion posicionImpacto(Tablero tablero, Posicion origen, Direccion direccion) {
        return origen.obtenerAdyacente(direccion);
    }

    protected abstract void disparar(Tablero tablero, Posicion origen, Posicion objetivo);
}