package edu.fiuba.algo3.modelo.unidades.vek;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

class AtaqueAnunciado implements AnuncioDeAtaque {
    private final Direccion direccion;

    AtaqueAnunciado(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public AnuncioDeAtaque anunciar(Direccion direccion) {
        return new AtaqueAnunciado(direccion);
    }

    @Override
    public AnuncioDeAtaque ejecutar(Vek vek, Posicion origen, Tablero tablero) {
        Posicion objetivo = origen.obtenerAdyacente(direccion);
        vek.atacar(origen, objetivo, tablero);
        return new SinAtaqueAnunciado();
    }
}