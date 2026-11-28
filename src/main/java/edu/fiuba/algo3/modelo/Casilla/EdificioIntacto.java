package edu.fiuba.algo3.modelo.Casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;

public class EdificioIntacto implements EstadoEdificio{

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
        if (danio > 0) {
            redElectrica.restarEnergia(DANIO_A_LA_RED);
            return new EdificioDestruido();
        }
        return this;
    }

    @Override
    public void recibirUnidadEmpujada(Edificio edificio, Unidad empujada, Casilla origen, Casilla destino) {
        empujada.recibirDanio(Unidad.DANIO_COLISION);
        edificio.recibirAtaque(Unidad.DANIO_COLISION);
    }
}
