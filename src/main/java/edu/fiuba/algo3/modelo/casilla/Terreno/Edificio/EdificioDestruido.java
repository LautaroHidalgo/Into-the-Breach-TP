package edu.fiuba.algo3.modelo.casilla.Terreno.Edificio;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.Transitibilidad.*;
import edu.fiuba.algo3.modelo.unidades.Unidad;

class EdificioDestruido implements EstadoEdificio {

    private final Transitabilidad transitabilidad = new TransitabilidadLibre();

    
    public Transitabilidad transitabilidad() {
        return transitabilidad;
    }

    @Override
    public EstadoEdificio recibirAtaque(int danio, RedElectrica redElectrica) {
        return this;
    }

    @Override
    public void recibirUnidadEmpujada(Edificio edificio, Unidad empujada, Casilla origen, Casilla destino) {
        origen.liberar();
        destino.recibirUnidad(empujada);
    }

    @Override
    public boolean estaIntacto() {
        return false;
    }
}
