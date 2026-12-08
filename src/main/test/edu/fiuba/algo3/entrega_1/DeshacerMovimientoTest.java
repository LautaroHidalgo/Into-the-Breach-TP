package edu.fiuba.algo3.entrega_1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import edu.fiuba.algo3.modelo.unidades.mech.MechCanon;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;
import edu.fiuba.algo3.modelo.tablero.excepciones.MovimientoNoPermitidoException;

import java.io.File;

public class DeshacerMovimientoTest {

    @Test
    public void noSePuedeDeshacerUnMovimientoDespuesDeQueElMechAtaco() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaParaMovimiento.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);
        Posicion origen = new Posicion(1, 2);
        Posicion destino = new Posicion(1, 3);
        Posicion posVek = new Posicion(1, 4);

        MechCombate mech = new MechCombate();
        Saltador vek = new Saltador();
        tablero.posicionarUnidad(origen, mech);
        tablero.posicionarUnidad(posVek, vek);

        // ACT
        turno.moverUnidad(origen, destino);
        mech.atacar(destino, posVek, tablero);

        // ASSERT
        assertThrows(
                AccionNoPermitidaException.class,
                () -> turno.deshacerMovimiento(destino),
                "El turno debería rechazar deshacer el movimiento si el Mech ya atacó"
        );
    }

    @Test
    public void noSePuedeDeshacerUnMovimientoMasDeUnaVezPorTurno() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaParaMovimiento.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);
        Posicion origen = new Posicion(1, 2);
        Posicion primerDestino = new Posicion(1, 3);
        Posicion segundoDestino = new Posicion(1, 4);

        MechCombate mech = new MechCombate();
        tablero.posicionarUnidad(origen, mech);

        // ACT
        turno.moverUnidad(origen, primerDestino);
        turno.deshacerMovimiento(primerDestino);
        turno.moverUnidad(origen, segundoDestino);

        // ASSERT
        assertThrows(
                MovimientoNoPermitidoException.class,
                () -> turno.deshacerMovimiento(segundoDestino),
                "No deberia deshacer un movimiento más de una vez por turno."
        );
    }

    @Test
    public void dosMechsDistintosNoPuedenDeshacerSuMovimientoEnElMismoTurno() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaParaMovimiento.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);
        Posicion origenMech1 = new Posicion(1, 2);
        Posicion destinoMech1 = new Posicion(1, 3);
        Posicion origenMech2 = new Posicion(2, 2);
        Posicion destinoMech2 = new Posicion(2, 3);

        MechCombate mech1 = new MechCombate();
        MechCanon mech2 = new MechCanon();
        tablero.posicionarUnidad(origenMech1, mech1);
        tablero.posicionarUnidad(origenMech2, mech2);

        // ACT
        turno.moverUnidad(origenMech1, destinoMech1);
        turno.moverUnidad(origenMech2, destinoMech2);
        turno.deshacerMovimiento(destinoMech1);

        // ASSERT
        assertThrows(
                MovimientoNoPermitidoException.class,
                () -> turno.deshacerMovimiento(destinoMech2),
                "Un segundo Mech no debería poder deshacer si otro Mech ya deshizo en el mismo turno."
        );
    }

    @Test
    public void noSePuedeDeshacerEnUnaCasillaDondeNoHuboMovimiento() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaParaMovimiento.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);
        Posicion posicionMech = new Posicion(1, 2);

        MechCombate mech = new MechCombate();
        tablero.posicionarUnidad(posicionMech, mech);

        // ACT & ASSERT
        assertThrows(
                MovimientoNoPermitidoException.class,
                () -> turno.deshacerMovimiento(posicionMech),
                "No debería poder deshacer si la unidad todavía no se movió."
        );
    }

    // Verifica la corrección de la Entrega 2: como los movimientos se asocian a la Unidad
    // y no a la posición destino, si un Mech se mueve y luego es empujado a otra casilla,
    // igualmente puede deshacer su movimiento desde su nueva posición y volver al origen.
    @Test
    public void sePuedeDeshacerElMovimientoDeUnMechAunqueHayaSidoEmpujado() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaParaMovimiento.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);
        Posicion origenMech1 = new Posicion(1, 3);
        Posicion destinoMech1 = new Posicion(1, 4);
        Posicion posicionTrasEmpuje = new Posicion(1, 5);
        Posicion posMech2 = new Posicion(1, 2);

        MechCombate mech1 = new MechCombate();
        MechCanon mech2 = new MechCanon();
        tablero.posicionarUnidad(origenMech1, mech1);
        tablero.posicionarUnidad(posMech2, mech2);

        // ACT
        turno.moverUnidad(origenMech1, destinoMech1);
        mech2.atacar(posMech2, destinoMech1, tablero);
        turno.deshacerMovimiento(posicionTrasEmpuje);

        // ASSERT
        assertTrue(tablero.unidadEstaEn(mech1, origenMech1));
        assertFalse(tablero.estaOcupada(posicionTrasEmpuje));
    }

    @Test
    public void noSePuedeDeshacerSiOtraUnidadOcupoLaCasillaDeOrigen() {
        // ARRANGE
        File mapa = new File("src/main/mapas/mapaSinObstaculos.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());
        Turno turno = new Turno(tablero);

        Posicion origenMechA = new Posicion(3, 3);
        Posicion destinoMechA = new Posicion(3, 5);
        Posicion origenMechB = new Posicion(3, 2);

        MechCombate mechA = new MechCombate();
        MechCanon mechB = new MechCanon();
        tablero.posicionarUnidad(origenMechA, mechA);
        tablero.posicionarUnidad(origenMechB, mechB);

        // ACT
        turno.moverUnidad(origenMechA, destinoMechA);
        turno.moverUnidad(origenMechB, origenMechA);

        // ASSERT
        assertThrows(
                MovimientoNoPermitidoException.class,
                () -> turno.deshacerMovimiento(destinoMechA)
        );
        assertTrue(tablero.unidadEstaEn(mechA, destinoMechA));
        assertTrue(tablero.unidadEstaEn(mechB, origenMechA));
    }
}
