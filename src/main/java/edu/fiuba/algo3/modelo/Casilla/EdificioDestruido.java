package edu.fiuba.algo3.modelo.Casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;

public class EdificioDestruido implements EstadoEdificio {

    @Override
    public boolean esTransitable() {
        return true;
    }

    @Override
    public boolean bloqueaDisparos() {
        return false;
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
}
