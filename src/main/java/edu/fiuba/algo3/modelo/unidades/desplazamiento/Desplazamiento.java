package edu.fiuba.algo3.modelo.unidades.desplazamiento;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public interface Desplazamiento {

    void terminarEnAcido(Unidad unidad);

    void terminarEnAgua(Unidad unidad);

    boolean puedeAtacarDesdeElAgua();

    boolean puedeAtravesar(Casilla casilla);

    boolean esInmuneAPeligrosDeTerreno();
}