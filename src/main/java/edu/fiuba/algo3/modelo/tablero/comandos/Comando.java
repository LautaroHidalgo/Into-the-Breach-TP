package edu.fiuba.algo3.modelo.tablero.comandos;

import edu.fiuba.algo3.modelo.casilla.Casilla;

public interface Comando {
    void ejecutar();
    void deshacer(Casilla casillaActual);

    default boolean correspondeA(Casilla casilla) {
        return false;
    }

    default boolean puedeDeshacerse() {
        return false;
    }

    default Comando registrarEnTurno(Comando nuevoMovimiento) {
        return nuevoMovimiento;
    }

    default boolean permiteDeshacerEnElTurno() {
        return true;
    }
}