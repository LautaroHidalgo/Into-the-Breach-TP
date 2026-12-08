package edu.fiuba.algo3.modelo.unidades.estadosalud;

public class Sano implements EstadoSalud {

    @Override
    public int calcularDanio(int danioBase) {
        return danioBase;
    }

    @Override
    public EstadoSalud contaminar() {
        return new Contaminado();
    }

    @Override
    public boolean estaContaminado() {
        return false;
    }
}