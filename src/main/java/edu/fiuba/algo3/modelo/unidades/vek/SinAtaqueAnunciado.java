package edu.fiuba.algo3.modelo.unidades.vek;

import java.util.List;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

class SinAtaqueAnunciado implements AnuncioDeAtaque {

    @Override
    public AnuncioDeAtaque anunciar(Direccion direccion) {
        return new AtaqueAnunciado(direccion);
    }

    @Override
    public void ejecutar(Vek vek, Posicion origen, Tablero tablero) {
        // no se ejecuta un ataque, solo se anunció
    }

    @Override
    public void agregarPosicionAnunciada(Vek vek, Posicion origen, Tablero tablero, List<Posicion> posiciones) {
    }
}