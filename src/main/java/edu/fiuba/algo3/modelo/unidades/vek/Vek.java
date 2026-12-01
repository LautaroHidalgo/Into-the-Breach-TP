package edu.fiuba.algo3.modelo.unidades.vek;

import edu.fiuba.algo3.modelo.armas.Arma;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.UnidadDeCombate;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;

public abstract class Vek extends UnidadDeCombate {
    private AnuncioDeAtaque anuncioDeAtaque = new SinAtaqueAnunciado();

    protected Vek(int vida, int movimiento, Arma arma, Desplazamiento desplazamiento) {
        super(vida, movimiento, arma, desplazamiento);
    }

    @Override
    public void caerAlAgua() {
        morir();
    }

    public void anunciarAtaque(Direccion direccion) {
        this.anuncioDeAtaque = anuncioDeAtaque.anunciar(direccion);
    }

    public void ejecutarAtaque(Tablero tablero) {
        if (estaViva()) {
            anuncioDeAtaque.ejecutar(this, posicion, tablero);
        }
        anuncioDeAtaque = new SinAtaqueAnunciado();
    }

    public boolean puedeAtacarDesde(Posicion origen, Posicion posicion, Posicion objetivo, Tablero tablero) {
        return arma.alcance()
    }
}
