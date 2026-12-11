package edu.fiuba.algo3.modelo.unidades.estadoturno;

public abstract class EstadoTurno {

    public abstract EstadoTurno registrarMovimiento();

    public abstract EstadoTurno deshacerMovimiento();

    public void verificarQuePuedeAtacar() {
    }

    public EstadoTurno registrarAtaque() {
        return new Agotado();
    }

    public boolean puedeMoverse() {
        return false;
    }

    public boolean puedeAtacar() {
        return true;
    }

    public boolean puedeDeshacer() {
        return false;
    }
}