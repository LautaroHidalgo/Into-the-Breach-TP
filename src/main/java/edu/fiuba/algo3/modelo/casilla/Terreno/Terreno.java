package edu.fiuba.algo3.modelo.casilla.Terreno;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.Transitibilidad.Transitabilidad;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Terreno {

    protected Transitabilidad transitabilidad;

    protected Terreno(Transitabilidad transitabilidad) {
        this.transitabilidad = transitabilidad;
    }

    public boolean esIgual(Terreno otroTerreno) {
        return this.getClass() == otroTerreno.getClass();
    }

    public boolean esTransitable(Unidad unidadRecibida) {
        return false;
    }


    public void recibirAtaque(int danio) {
    }

    public boolean bloqueaDisparos() {
        return true;
    }


    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        empujada.recibirDanioPorColision();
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
        return false;
    }

    public boolean esTransitablePorUnidadVoladora() {
        return false;
    }

    public boolean permiteFinalizarMovimientoTerrestre() {
        return false;
    }

    public boolean permiteFinalizarMovimientoVolador() {
        return false;
    }
}

