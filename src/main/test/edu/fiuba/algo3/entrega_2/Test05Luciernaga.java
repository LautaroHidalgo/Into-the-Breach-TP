//Cambio: archivo nuevo. La Luciérnaga contamina a la unidad que impacta y la contaminación no se acumula.
package edu.fiuba.algo3.entrega_2;

import edu.fiuba.algo3.modelo.armas.ObjetivoInvalidoException;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Montania;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mech.MechArtilleria;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Luciernaga;

import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class Test05Luciernaga {

    @Test
    public void test05ALaLuciernagaDaniaYContaminaSinEmpujar() {
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());

        Luciernaga luciernaga = new Luciernaga();
        MechCombate mech = new MechCombate();

        Posicion posicionLuciernaga = new Posicion(3, 0);
        Posicion posicionMech = new Posicion(3, 3);

        tablero.posicionarUnidad(posicionLuciernaga, luciernaga);
        tablero.posicionarUnidad(posicionMech, mech);

        luciernaga.atacar(posicionLuciernaga, posicionMech, tablero);

        assertEquals(2, mech.vida());
        assertTrue(tablero.unidadEstaEn(mech, posicionMech));

        // La contaminación duplica el daño recibido posteriormente.
        mech.recibirDanio(1);

        assertEquals(0, mech.vida());
    }

    @Test
    public void test05BLaContaminacionNoSeAcumula() {
        // Dos disparos de artillería empujan al Mech sobre dos casillas de Ácido consecutivas sin causarle daño.

        Tablero tablero = new Tablero(new File("src/main/mapas/mapaTestAcido.csv"), new RedElectrica());
        MechCombate mech = new MechCombate();
        MechArtilleria primeraArtilleria = new MechArtilleria();
        MechArtilleria segundaArtilleria = new MechArtilleria();
        Luciernaga luciernaga = new Luciernaga();

        Posicion posicionInicialMech = new Posicion(2, 5);
        Posicion posicionPrimeraArtilleria = new Posicion(4, 6);
        Posicion posicionSegundaArtilleria = new Posicion(5, 5);
        Posicion posicionLuciernaga = new Posicion(2, 1);

        tablero.posicionarUnidad(posicionInicialMech, mech);
        tablero.posicionarUnidad(posicionPrimeraArtilleria, primeraArtilleria);
        tablero.posicionarUnidad(posicionSegundaArtilleria, segundaArtilleria);
        tablero.posicionarUnidad(posicionLuciernaga, luciernaga);

        primeraArtilleria.atacar(posicionPrimeraArtilleria, new Posicion(2, 6), tablero);
        segundaArtilleria.atacar(posicionSegundaArtilleria, new Posicion(2, 5), tablero);

        Posicion posicionFinalMech = new Posicion(2, 3);

        assertTrue(tablero.unidadEstaEn(mech, posicionFinalMech));
        assertEquals(3, mech.vida());

        // La contaminación no se acumula: el escupitajo inflige 2 puntos de daño en lugar de 4.

        luciernaga.atacar(posicionLuciernaga, posicionFinalMech, tablero);

        assertEquals(1, mech.vida());
    }

    @Test
    public void test05CluciernagaNoPuedeAtacarUnaUnidadDetrasDeUnObstaculo() {
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());

        Luciernaga luciernaga = new Luciernaga();
        MechCombate mech = new MechCombate();
        Casilla obstaculo = new Casilla(new Montania());

        Posicion posicionLuciernaga = new Posicion(3, 0);
        Posicion posicionObstaculo = new Posicion(3, 2);
        Posicion posicionMech = new Posicion(3, 4);

        tablero.posicionarUnidad(posicionLuciernaga, luciernaga);
        tablero.agregarCasilla(posicionObstaculo, obstaculo);
        tablero.posicionarUnidad(posicionMech, mech);

        assertThrows(ObjetivoInvalidoException.class,
                () -> luciernaga.atacar(posicionLuciernaga, posicionMech, tablero));

        assertEquals(3, mech.vida());
        assertTrue(tablero.unidadEstaEn(mech, posicionMech));

        // El ataque inválido tampoco debe contaminar al Mech.
        mech.recibirDanio(1);

        assertEquals(2, mech.vida());
    }
}