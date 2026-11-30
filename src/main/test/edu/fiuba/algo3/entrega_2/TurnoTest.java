package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.*;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.Turno;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;
import org.junit.jupiter.api.Test;

import java.io.File;

public class TurnoTest {

    // al avanzar al siguiente turno se reinicia
    // tanto el estado de turno de las unidades (vuelven a poder moverse y atacar)
    // como la posibilidad de deshacer un movimiento en el nuevo turno.
    @Test
    public void alAvanzarDeTurnoSeReinicianLasUnidadesYLaOpcionDeDeshacer() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaParaMovimiento.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);

        Posicion posInicialMech = new Posicion(1, 1);
        Posicion posPaso1 = new Posicion(1, 2);
        Posicion posPaso2 = new Posicion(1, 3);
        Posicion posVek = new Posicion(1, 4);

        MechCombate mech = new MechCombate();
        Saltador vek = new Saltador();
        tablero.posicionarUnidad(posInicialMech, mech);
        tablero.posicionarUnidad(posVek, vek);

        turno.moverUnidad(posInicialMech, posPaso1);
        turno.deshacerMovimiento(posPaso1);
        turno.moverUnidad(posInicialMech, posPaso2);
        mech.atacar(posPaso2, posVek, tablero);

        // ACT:
        turno.avanzarTurno();
        turno.moverUnidad(posPaso2, posPaso1);
        turno.deshacerMovimiento(posPaso1);

        // ASSERT:
        assertEquals(2, turno.numeroActual());
        assertTrue(tablero.unidadEstaEn(mech, posPaso2));
    }
}