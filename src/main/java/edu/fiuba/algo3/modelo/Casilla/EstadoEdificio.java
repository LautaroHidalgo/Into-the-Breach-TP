package edu.fiuba.algo3.modelo.Casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;

public interface EstadoEdificio {

    boolean esTransitable();

    boolean bloqueaDisparos();

    EstadoEdificio recibirAtaque(int danio, RedElectrica redElectrica);

    void recibirUnidadEmpujada(Edificio edificio, Unidad empujada, Casilla origen, Casilla destino);

}
