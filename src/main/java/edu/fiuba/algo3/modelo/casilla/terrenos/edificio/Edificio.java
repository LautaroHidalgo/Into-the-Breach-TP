package edu.fiuba.algo3.modelo.casilla.terrenos.edificio;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Terreno;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.Transitabilidad;
import edu.fiuba.algo3.modelo.casilla.transitabilidad.TransitabilidadObstaculo;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Edificio extends Terreno {

    private final RedElectrica redElectrica;
    private EstadoEdificio estado = new EdificioIntacto();

    public Edificio(RedElectrica redElectrica) {
        super(new TransitabilidadObstaculo());
        this.redElectrica = redElectrica;
    }

    @Override
    protected Transitabilidad transitabilidad() {
        return estado.transitabilidad();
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
        return estado.estaIntacto();
    }

    @Override public String nombre() { return estado.nombre(); }
}