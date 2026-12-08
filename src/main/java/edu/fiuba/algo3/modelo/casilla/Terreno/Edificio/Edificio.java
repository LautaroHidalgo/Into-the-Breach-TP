package edu.fiuba.algo3.modelo.casilla.Terreno.Edificio;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.Terreno.Terreno;
import edu.fiuba.algo3.modelo.casilla.Transitibilidad.*;
import edu.fiuba.algo3.modelo.unidades.Unidad;

/**
 * Edificio
 */
public class Edificio extends Terreno{

    private final RedElectrica redElectrica;
    private EstadoEdificio estado;

    public Edificio(RedElectrica redElectrica) {
        super(new TransitabilidadObstaculo());
        this.redElectrica = redElectrica;
        this.estado = new EdificioIntacto();
    }

    @Override
    public void recibirAtaque(int danio) {
        this.estado = this.estado.recibirAtaque(danio, this.redElectrica);
        this.transitabilidad = new TransitabilidadLibre();
    }

    @Override
    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        this.estado.recibirUnidadEmpujada(this, empujada, origen, destino);
    }

    @Override
    public boolean esEdificioIntacto() {
        return estado.estaIntacto();
    }
}
