package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Montania;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mech.MechCanon;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import static org.junit.jupiter.api.Assertions.*;

public class MuerteDeUnidadesTest {

    private Tablero tablero;
    private final Posicion posicionMech = new Posicion(3,3);
    private final Posicion posicionVek = new Posicion(3,4);

    @BeforeEach
    public void setUp() {
        this.tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());
    }

    @Test
    public void unaUnidadQueMuerePorUnAtaqueSeRetiraDelTablero() {
        MechCombate mech = new MechCombate();
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(posicionMech, mech);
        tablero.posicionarUnidad(posicionVek, saltador);

        mech.atacar(posicionMech, posicionVek, tablero);

        assertFalse(saltador.estaViva());
        assertFalse(tablero.estaOcupada(posicionVek));
        assertFalse(tablero.estaOcupada(new Posicion(3,5)));
    }

    @Test
    public void unaUnidadQueMuerePorChocarContraUnObstaculoSeRetiraDelTablero() {
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(posicionVek, saltador);
        tablero.agregarCasilla(new Posicion(3, 5), new Casilla(new Montania()));
        tablero.atacar(posicionVek, 1);

        tablero.empujarUnidad(posicionVek, Direccion.DERECHA);

        assertFalse(saltador.estaViva());
        assertFalse(tablero.estaOcupada(posicionVek));
    }

    @Test
    public void siAmbasUnidadesMuerenEnUnChoqueLasDosSeRetiranDelTablero() {
        Saltador empujado = new Saltador();
        Saltador contraElQueChoca = new Saltador();
        Posicion siguiente = new Posicion(3, 5);
        tablero.posicionarUnidad(posicionVek, empujado);
        tablero.posicionarUnidad(siguiente, contraElQueChoca);
        tablero.atacar(posicionVek, 1);
        tablero.atacar(siguiente, 1);

        tablero.empujarUnidad(posicionVek, Direccion.DERECHA);

        assertFalse(tablero.estaOcupada(posicionVek));
        assertFalse(tablero.estaOcupada(siguiente));
    }

    @Test
    public void unaUnidadPuedeMoverseALaCasillaDondeMurioOtra() {
        MechCombate mech = new MechCombate();
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(posicionMech, mech);
        tablero.posicionarUnidad(posicionVek, saltador);
        tablero.atacar(posicionVek, 2);

        tablero.moverUnidad(posicionMech, posicionVek);

        assertTrue(tablero.unidadEstaEn(mech, posicionVek));
    }

    @Test
    public void unaUnidadMuertaNoFrenaLosDisparos() {
        MechCanon canon = new MechCanon();
        Saltador muerto = new Saltador();
        Luciernaga detras = new Luciernaga();
        tablero.posicionarUnidad(posicionMech, canon);
        tablero.posicionarUnidad(posicionVek, muerto);
        tablero.posicionarUnidad(new Posicion(3, 6), detras);
        tablero.atacar(posicionVek, 2);

        canon.atacar(posicionMech, new Posicion(3, 6), tablero);

        assertEquals(2, detras.vida());
    }
}
