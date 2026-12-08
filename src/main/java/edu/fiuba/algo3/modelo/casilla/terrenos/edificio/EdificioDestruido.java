package edu.fiuba.algo3.modelo.casilla.terrenos.edificio;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.Transitabilidad;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.TransitabilidadLibre;
import edu.fiuba.algo3.modelo.unidades.Unidad;

class EdificioDestruido implements EstadoEdificio {

    private final Transitabilidad transitabilidad = new TransitabilidadLibre();

    @Override
    public EstadoEdificio recibirAtaque(int danio, RedElectrica redElectrica) {
        return this;
    }

    @Override
    public void recibirUnidadEmpujada(Edificio edificio, Unidad empujada, Casilla origen, Casilla destino) {
        transitabilidad.recibirUnidadEmpujada(empujada, origen, destino);
    }

    @Override
    public boolean estaIntacto() {
        return false;
    }

    @Override
    public Transitabilidad transitabilidad() {
        return transitabilidad;
    }

    @Override public String nombre() { return "EdificioDestruido"; }
}