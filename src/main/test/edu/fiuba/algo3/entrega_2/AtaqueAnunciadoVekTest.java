package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.*;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.Turno;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Avispon;
import edu.fiuba.algo3.modelo.unidades.vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;

import org.junit.jupiter.api.Test;

import java.io.File;

public class AtaqueAnunciadoVekTest {

        @Test
        public void test07LosVekAnuncianSuAtaqueYSeEjecutanEnElOrdenAnunciado() {
                // ARRANGE
                File mapa = new File("src/main/mapas/mapaTestVeks.csv");
                Tablero tablero = new Tablero(mapa, new RedElectrica());
                Turno turno = new Turno(tablero);

                Posicion posSaltador = new Posicion(1, 3);
                Posicion posAvispon = new Posicion(1, 4);
                Posicion posMech = new Posicion(0, 4);

                Saltador saltador = new Saltador();
                Avispon avispon = new Avispon();
                MechCombate mech = new MechCombate();

                tablero.posicionarUnidad(posSaltador, saltador);
                tablero.posicionarUnidad(posAvispon, avispon);
                tablero.posicionarUnidad(posMech, mech);

                // ACT
                turno.anunciarAtaqueVek(saltador, Direccion.DERECHA);
                turno.anunciarAtaqueVek(avispon, Direccion.ARRIBA);
                turno.ejecutarAtaquesAnunciados();

                // ASSERT
                assertEquals(0, avispon.vida());
                assertFalse(avispon.estaViva());
                assertEquals(3, mech.vida());
        }

        @Test
        public void test07BElOrdenDeAnuncioCambiaElResultadoCuandoLuciernagaAtacaAntesQueAvispon() {
                // ARRANGE
                File mapa = new File("src/main/mapas/mapaTestVeks.csv");
                Tablero tablero = new Tablero(mapa, new RedElectrica());
                Turno turno = new Turno(tablero);

                Posicion posMech = new Posicion(1, 3);
                Posicion posLuciernaga = new Posicion(1, 2);
                Posicion posAvispon = new Posicion(1, 4);

                MechCombate mech = new MechCombate();
                Luciernaga luciernaga = new Luciernaga();
                Avispon avispon = new Avispon();

                tablero.posicionarUnidad(posMech, mech);
                tablero.posicionarUnidad(posLuciernaga, luciernaga);
                tablero.posicionarUnidad(posAvispon, avispon);

                // ACT
                turno.anunciarAtaqueVek(luciernaga, Direccion.DERECHA);
                turno.anunciarAtaqueVek(avispon, Direccion.IZQUIERDA);
                turno.ejecutarAtaquesAnunciados();

                // ASSERT
                assertEquals(0, mech.vida());
                assertFalse(mech.estaViva());
        }
}