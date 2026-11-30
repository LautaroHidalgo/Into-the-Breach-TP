package edu.fiuba.algo3.modelo.unidades.vek;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public interface AnuncioDeAtaque {
    AnuncioDeAtaque anunciar(Direccion direccion);
    AnuncioDeAtaque ejecutar(Vek vek, Posicion origen, Tablero tablero);
}