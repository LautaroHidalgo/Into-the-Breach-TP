
package edu.fiuba.algo3.modelo.Tablero;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Suelo;
import edu.fiuba.algo3.modelo.casilla.terrenos.Montania;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PosicionamientoUnidadTest {

    private Tablero tablero;
    private RedElectrica redElectrica;
    private final Posicion origen = new Posicion(1, 1);
    private final Posicion destino = new Posicion(1, 2);

    @BeforeEach
    public void setUp() {
        tablero = new Tablero();
        redElectrica = new RedElectrica();

        tablero.agregarCasilla(origen, new Casilla(new Suelo()));
        tablero.agregarCasilla(destino, new Casilla(new Suelo()));
    }

    @Test
    public void noSePuedePosicionarUnaUnidadSobreOtra() {
        MechCombate mech = new MechCombate();
        Saltador saltador = new Saltador();

        tablero.posicionarUnidad(origen, mech);
        assertThrows(AccionNoPermitidaException.class, () -> tablero.posicionarUnidad(origen, saltador));
        assertTrue(tablero.unidadEstaEn(mech, origen));
        assertFalse(tablero.unidadEstaEn(saltador, origen));
    }

    @Test
    public void noSePuedePosicionarUnaUnidadSobreUnaMontania() {
        tablero.agregarCasilla(destino, new Casilla(new Montania()));
        MechCombate mech = new MechCombate();
        assertThrows(AccionNoPermitidaException.class, () -> tablero.posicionarUnidad(destino, mech));
        assertFalse(tablero.estaOcupada(destino));
    }

    @Test
    public void noSePuedePosicionarUnaUnidadSobreUnEdificioIntacto() {
        tablero.agregarCasilla(destino, new Casilla(new Edificio(redElectrica)));
        MechCombate mech = new MechCombate();
        assertThrows(AccionNoPermitidaException.class, () -> tablero.posicionarUnidad(destino, mech));
        assertFalse(tablero.estaOcupada(destino));
        assertEquals(5, redElectrica.getEnergia());
    }

    @Test
    public void noSePuedePosicionarLaMismaUnidadEnDosCasillas() {
        MechCombate mech = new MechCombate();
        tablero.posicionarUnidad(origen, mech);
        assertThrows(AccionNoPermitidaException.class, () -> tablero.posicionarUnidad(destino, mech));
        assertTrue(tablero.unidadEstaEn(mech, origen));
        assertFalse(tablero.estaOcupada(destino));
    }

    @Test
    public void sePuedePosicionarUnaUnidadSobreUnEdificioDestruido() {
        tablero.agregarCasilla(destino, new Casilla(new Edificio(redElectrica)));

        tablero.atacar(destino, 1);
        MechCombate mech = new MechCombate();

        tablero.posicionarUnidad(destino, mech);

        assertTrue(tablero.unidadEstaEn(mech, destino));
        assertEquals(3, mech.vida());
    }

    
}
