package edu.fiuba.algo3.modelo.casilla.terrenos;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.Transitabilidad;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public abstract class Terreno {

    private final Transitabilidad transitabilidad;

    protected Terreno(Transitabilidad transitabilidad) {
        this.transitabilidad = transitabilidad;
    }

    public abstract String nombre();

    protected Transitabilidad transitabilidad() {
        return transitabilidad;
    }

    public boolean esIgual(Terreno otroTerreno) {
        return this.getClass() == otroTerreno.getClass();
    }

    public void recibirAtaque(int danio) {
    }

    public boolean bloqueaDisparos() {
        return transitabilidad().bloqueaDisparos();
    }

    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        transitabilidad().recibirUnidadEmpujada(empujada, origen, destino);
    }

    public void aplicarEfecto(Unidad unidad) {
    }

    public boolean permiteAtacar(Unidad unidad) {
        return true;
    }

    public boolean esEdificioIntacto() {
        return false;
    }

    public boolean esTransitablePorUnidadTerrestre() {
        return transitabilidad().esTransitablePorUnidadTerrestre();
    }

    public boolean esTransitablePorUnidadVoladora() {
        return transitabilidad().esTransitablePorUnidadVoladora();
    }

    public boolean permiteFinalizarMovimientoMech() {
        return transitabilidad().permiteFinalizarMovimientoMech();
    }

    public boolean permiteFinalizarMovimientoVekTerrestre() {
        return transitabilidad().permiteFinalizarMovimientoVekTerrestre();
    }

    public boolean permiteFinalizarMovimientoVolador() {
        return transitabilidad().permiteFinalizarMovimientoVolador();
    }
}