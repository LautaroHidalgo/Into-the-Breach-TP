package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;

class EdificioIntacto implements EstadoEdificio {

    private static final int DANIO_A_LA_RED = 1;

    @Override
    public boolean esTransitable() {
        return false;
    }

    @Override
    public boolean bloqueaDisparos() {
        return true;
    }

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

    
}
