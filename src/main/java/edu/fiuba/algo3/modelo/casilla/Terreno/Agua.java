package edu.fiuba.algo3.modelo.casilla.Terreno;
import edu.fiuba.algo3.modelo.casilla.Transitibilidad.TransitabilidadPeligrosa;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Agua extends Terreno {

    public Agua() {
        super(new TransitabilidadPeligrosa());
    }

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.terminarEnAgua();
    }

    @Override
    public boolean permiteAtacar(Unidad unidad) {
        return unidad.puedeAtacarDesdeElAgua();
    }
}
