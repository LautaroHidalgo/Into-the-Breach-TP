package edu.fiuba.algo3.modelo.unidades.vek;

import java.util.List;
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
    public void ejecutar(Vek vek, Posicion origen, Tablero tablero) {
        vek.atacarEnDireccion(origen, direccion, tablero);
    }

    @Override
    public void agregarPosicionAnunciada(Vek vek, Posicion origen, Tablero tablero, List<Posicion> posiciones) {
        Posicion impacto = vek.posicionImpacto(tablero, origen, direccion);
        if (tablero.estaDentro(impacto)) {
            posiciones.add(impacto);
        }
    }
}