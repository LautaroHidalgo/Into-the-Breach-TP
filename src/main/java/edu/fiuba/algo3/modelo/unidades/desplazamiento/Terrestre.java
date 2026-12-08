package edu.fiuba.algo3.modelo.unidades.desplazamiento;

import edu.fiuba.algo3.modelo.casilla.terrenos.Terreno;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Terrestre implements Desplazamiento {

    @Override
    public void terminarEnAcido(Unidad unidad) {
        unidad.recibirContaminacion();
    }

    @Override
    public void terminarEnAgua(Unidad unidad) {
        unidad.caerAlAgua();
    }

    @Override
    public boolean puedeAtacarDesdeElAgua() {
        return false;
    }

    public boolean puedeTransitar(Terreno terreno){
        return terreno.esTransitablePorUnidadTerrestre();
    }

    public boolean puedePosicionarse(Terreno terreno){
        return terreno.permiteFinalizarMovimientoMech();
    }

    public boolean puedeSobrevolarUnidades() {
        return false;
    }
}