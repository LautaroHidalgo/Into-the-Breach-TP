package edu.fiuba.algo3.modelo.unidades.vek;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

class SinAtaqueAnunciado implements AnuncioDeAtaque {

    @Override
    public AnuncioDeAtaque anunciar(Direccion direccion) {
        return new AtaqueAnunciado(direccion);
    }

    @Override
    public AnuncioDeAtaque ejecutar(Vek vek, Posicion origen, Tablero tablero) {
        return this;
    }
}