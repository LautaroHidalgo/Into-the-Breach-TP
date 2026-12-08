package edu.fiuba.algo3.modelo.casilla.terrenos;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.TransitabilidadPeligrosa;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Agua extends Terreno {

    public Agua() {
        super(new TransitabilidadPeligrosa());
    }

    @Override public String nombre() { return "Agua"; }

    @Override
    public void aplicarEfecto(Unidad unidad) {
        unidad.terminarEnAgua();
    }

    @Override
    public boolean permiteAtacar(Unidad unidad) {
        return unidad.puedeAtacarDesdeElAgua();
    }
}
