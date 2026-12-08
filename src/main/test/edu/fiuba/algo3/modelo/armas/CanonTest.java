package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Agua;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.vek.Luciernaga;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class CanonTest {

    private Tablero tablero;
    private Canon canon;
    private final Posicion origen = new Posicion(3, 0);

    @BeforeEach
    public void setUp() {
        tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());
        canon = new Canon();
    }

    @Test
    public void noPuedeDispararAUnaCasillaQueNoEstaEnLineaRecta() {
        Posicion posicionNoAlineada = new Posicion(4, 2);
        assertThrows(ObjetivoInvalidoException.class,
                () -> canon.atacar(tablero, origen, posicionNoAlineada));
    }

    @Test
    public void noPuedeDispararFueraDelTablero() {
        assertThrows(ObjetivoInvalidoException.class,
                () -> canon.atacar(tablero, origen, new Posicion(3, 9)));
    }

    @Test
    public void unEdificioFrenaElDisparo(){
        Luciernaga luciernagaDetras = new Luciernaga();
        Posicion posicionLuciernaga = new Posicion(3, 4);

        Posicion posicionEdificio = new Posicion(3,2);
        Casilla edificio = new Casilla(new Edificio(new RedElectrica()));

        tablero.agregarCasilla(posicionEdificio,edificio);
        tablero.posicionarUnidad(posicionLuciernaga, luciernagaDetras);

        assertThrows(ObjetivoInvalidoException.class, () -> 
        canon.atacar(tablero, origen, new Posicion(3, 4)));

        assertEquals(3, luciernagaDetras.vida());
    }

    @Test
    public void elAguaNoFrenaElDisparo(){
        Luciernaga vek = new Luciernaga();
        tablero.agregarCasilla(new Posicion(3,2), new Casilla(new Agua()));
        tablero.posicionarUnidad(new Posicion(3, 4), vek);

        canon.atacar(tablero, origen, new Posicion(3, 4));

        assertEquals(2, vek.vida());
    }

    @Test
    public void siNoHayNadaEnLineaElDisparoNoTieneEfecto() {
        assertDoesNotThrow(() -> canon.atacar(tablero, origen, new Posicion(3, 7)));
    }
}

