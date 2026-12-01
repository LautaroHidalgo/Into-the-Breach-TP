package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;

/**
 * Edificio
 */
public class Edificio extends Terreno{

    private final RedElectrica redElectrica;
    private EstadoEdificio estado;

    public Edificio(RedElectrica redElectrica) {
        this.redElectrica = redElectrica;
        this.estado = new EdificioIntacto();
    }

    @Override
    public boolean esTransitable() {
        return this.estado.esTransitable();
    }

    @Override
    public boolean bloqueaDisparos() {
        return this.estado.bloqueaDisparos();
    }

    @Override
    public void recibirAtaque(int danio) {
        this.estado = this.estado.recibirAtaque(danio, this.redElectrica);
    }

    @Override
    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        this.estado.recibirUnidadEmpujada(this, empujada, origen, destino);
    }

    @Override
    public boolean esEdificioIntacto() {
        return !esTransitable();
    }
}
