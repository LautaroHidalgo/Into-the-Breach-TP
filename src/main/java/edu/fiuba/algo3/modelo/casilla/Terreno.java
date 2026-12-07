package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;

public class Terreno {

    public boolean esIgual(Terreno otroTerreno) {
        return this.getClass() == otroTerreno.getClass();
    }

    public boolean esTransitable() {
        return false;
    }

    public void recibirAtaque(int danio) {
    }

    public boolean bloqueaDisparos() {
        return true;
    }

    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen, Casilla destino) {
        empujada.recibirDanioPorColision();
    }

    public void aplicarEfecto(Unidad unidad) {
    }

    public boolean permiteAtacar(Unidad unidad) {
        return true;
    }

    public boolean esEdificioIntacto() {
        return false;
    }

    public boolean permiteSobrevolar() {
        return true;
    }

    public boolean esSeguroPara(Desplazamiento desplazamiento) {
        return true;
    }
}