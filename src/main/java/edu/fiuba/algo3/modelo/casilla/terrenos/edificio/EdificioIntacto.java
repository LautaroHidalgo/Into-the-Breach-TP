package edu.fiuba.algo3.modelo.casilla.terrenos.edificio;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.Transitabilidad;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.TransitabilidadObstaculo;
import edu.fiuba.algo3.modelo.unidades.Unidad;

class EdificioIntacto implements EstadoEdificio {

    private static final int DANIO_A_LA_RED = 1;
    private final Transitabilidad transitabilidad = new TransitabilidadObstaculo();

    @Override
    public EstadoEdificio recibirAtaque(int danio, RedElectrica redElectrica) {
        redElectrica.restarEnergia(DANIO_A_LA_RED);
        return new EdificioDestruido();
    }

    @Override
    public void recibirUnidadEmpujada(Edificio edificio, Unidad empujada, Casilla origen, Casilla destino) {
        empujada.recibirDanioPorColision();
        edificio.recibirAtaque(Unidad.DANIO_COLISION);
    }

    @Override
    public boolean estaIntacto() {
        return true;
    }

    @Override
    public Transitabilidad transitabilidad() {
        return transitabilidad;
    }

    @Override public String nombre() { return "Edificio"; }
}