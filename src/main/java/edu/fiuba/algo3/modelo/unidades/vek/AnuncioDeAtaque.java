package edu.fiuba.algo3.modelo.unidades.vek;

import java.util.List;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public interface AnuncioDeAtaque {
    AnuncioDeAtaque anunciar(Direccion direccion);
    void ejecutar(Vek vek, Posicion origen, Tablero tablero);
    void agregarPosicionAnunciada(Vek vek, Posicion origen, Tablero tablero, List<Posicion> posiciones);
}