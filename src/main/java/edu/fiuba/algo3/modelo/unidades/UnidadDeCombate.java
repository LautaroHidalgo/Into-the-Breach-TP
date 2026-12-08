package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.armas.Arma;
import edu.fiuba.algo3.modelo.tablero.Direccion;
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

    public Posicion posicionImpacto(Tablero tablero, Posicion origen, Direccion direccion) {
        return arma.posicionImpacto(tablero, origen, direccion);
    }

    public void atacarEnDireccion(Posicion origen, Direccion direccion, Tablero tablero) {
        Posicion objetivo = posicionImpacto(tablero, origen, direccion);
        if (tablero.estaDentro(objetivo)) {
            atacar(origen, objetivo, tablero);
        }
    }

    public boolean puedeAtacarDesde(Tablero tablero, Posicion actual, Posicion origen, Posicion objetivo) {
        return arma.alcanceDesdePosicionHipotetica(tablero, actual, origen, objetivo);
    }

    @Override
    public boolean alcanzaObjetivo(Tablero tablero, Posicion origen, Posicion objetivo) {
        return arma.alcanza(tablero, origen, objetivo);
    }

}