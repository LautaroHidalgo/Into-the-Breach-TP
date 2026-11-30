package edu.fiuba.algo3.entrega_1;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.Turno;
import edu.fiuba.algo3.modelo.tablero.excepciones.MovimientoNoPermitidoException;
import edu.fiuba.algo3.modelo.tablero.excepciones.PosicionFueraDelTableroException;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Avispon;
import edu.fiuba.algo3.modelo.unidades.vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class MovimientoMechTest {

    private Tablero tablero;
    private Turno turno;
    private MechCombate mech;
    private final Posicion origen = new Posicion(2, 3);

    @BeforeEach
    public void setUp() {
        tablero = new Tablero(new File("src/main/mapas/mapaParaMovimiento.csv"), new RedElectrica());
        turno = new Turno(tablero);
        mech = new MechCombate();
        tablero.posicionarUnidad(origen, mech);
    }

    @Test
    public void elMechSeMueveAUnaCasillaAlcanzable() {
        // ACT
        tablero.moverUnidad(origen, new Posicion(1, 4));

        // ASSERT
        assertTrue(tablero.unidadEstaEn(mech, new Posicion(1, 4)));
        assertFalse(tablero.estaOcupada(origen));
    }

    @Test
    public void elMechNoPuedeMoverseMasLejosQueSuRango() {
        // ACT & ASSERT
        assertThrows(MovimientoNoPermitidoException.class,
                () -> tablero.moverUnidad(origen, new Posicion(5, 3)));
        assertTrue(tablero.unidadEstaEn(mech, origen));
    }

    @Test
    public void elMechNoPuedeMoverseAUnaMontania() {
        // ACT & ASSERT
        assertThrows(MovimientoNoPermitidoException.class,
                () -> tablero.moverUnidad(origen, new Posicion(1, 1)));
    }

    @Test
    public void elMechNoPuedeMoverseEncimaDeOtraUnidad() {
        // ARRANGE
        Saltador vek = new Saltador();
        tablero.posicionarUnidad(new Posicion(1, 3), vek);

        // ACT & ASSERT
        assertThrows(MovimientoNoPermitidoException.class,
                () -> tablero.moverUnidad(origen, new Posicion(1, 3)));
        assertTrue(tablero.unidadEstaEn(vek, new Posicion(1, 3)));
        assertTrue(tablero.unidadEstaEn(mech, origen));
    }

    @Test
    public void elMechNoPuedeMoverseFueraDelTablero() {
        // ACT & ASSERT
        assertThrows(MovimientoNoPermitidoException.class,
                () -> tablero.moverUnidad(origen, new Posicion(-1, 2)));
    }

    @Test
    public void unMovimientoInvalidoNoGastaElMovimientoDelTurno() {
        // ACT & ASSERT
        assertThrows(MovimientoNoPermitidoException.class,
                () -> tablero.moverUnidad(origen, new Posicion(1, 1)));

        tablero.moverUnidad(origen, new Posicion(1, 3));

        assertTrue(tablero.unidadEstaEn(mech, origen.esIgualA(new Posicion(1, 3)) ? origen : new Posicion(1, 3)));
    }

    @Test
    public void deshacerDevuelveAlMechExactamenteASuPosicionAnterior() {
        // ACT
        turno.moverUnidad(origen, new Posicion(1, 4));
        turno.deshacerMovimiento(new Posicion(1, 4));

        // ASSERT
        assertTrue(tablero.unidadEstaEn(mech, origen));
        assertFalse(tablero.estaOcupada(new Posicion(1, 4)));
    }

    @Test
    public void noSePuedeDeshacerSiNoHuboMovimiento() {
        // ACT & ASSERT
        assertThrows(MovimientoNoPermitidoException.class,
                () -> turno.deshacerMovimiento(origen));
    }

    @Test
    public void noSePuedeUbicarUnaUnidadFueraDelTablero() {
        // ACT & ASSERT
        assertThrows(PosicionFueraDelTableroException.class,
                () -> tablero.posicionarUnidad(new Posicion(8, 8), new Saltador()));
    }

    @Test
    public void cadaUnidadSeMueveSegunSuPropioRango() {
        // ARRANGE
        Tablero libre = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());
        libre.posicionarUnidad(new Posicion(3, 0), new Luciernaga());
        libre.posicionarUnidad(new Posicion(5, 0), new Avispon());

        // ACT & ASSERT
        assertTrue(libre.movimientosValidosDesde(new Posicion(3, 0)).contains(new Posicion(3, 2)));
        assertFalse(libre.movimientosValidosDesde(new Posicion(3, 0)).contains(new Posicion(3, 3)));
        assertTrue(libre.movimientosValidosDesde(new Posicion(5, 0)).contains(new Posicion(5, 4)));
        assertFalse(libre.movimientosValidosDesde(new Posicion(5, 0)).contains(new Posicion(5, 5)));
    }
}