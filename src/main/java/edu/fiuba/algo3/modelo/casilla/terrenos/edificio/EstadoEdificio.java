package edu.fiuba.algo3.modelo.casilla.terrenos.edificio;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.Transitabilidad;
import edu.fiuba.algo3.modelo.unidades.Unidad;

interface EstadoEdificio {

    EstadoEdificio recibirAtaque(int danio, RedElectrica redElectrica);

    void recibirUnidadEmpujada(Edificio edificio, Unidad empujada, Casilla origen, Casilla destino);

    boolean estaIntacto();

    Transitabilidad transitabilidad();

    String nombre();
}