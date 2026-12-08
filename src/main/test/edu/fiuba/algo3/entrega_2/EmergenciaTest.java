package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Acido;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Luciernaga;
import edu.fiuba.algo3.repositorios.LectorEmergenciasJSON;
import edu.fiuba.algo3.modelo.fases.*;

public class EmergenciaTest {
    
    @Test
    public void losVeksEmergenEnLasPosicionesDefinidasEnElJSON()
            throws IOException {

        File mapa = new File("src/main/mapas/mapaSinObstaculos.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());

        FaseEmergencia emergencia = new FaseEmergencia(
            new LectorEmergenciasJSON()
        );

        Posicion posicionAvispon = new Posicion(1, 3);
        Posicion posicionLuciernaga = new Posicion(4, 5);
        Posicion posicionSaltador = new Posicion(2, 6);

        emergencia.spawnearVeks(
            tablero, "src/main/mapas/emergenciaTest.json"
        );

        assertTrue(tablero.estaOcupada(posicionAvispon));
        assertTrue(tablero.estaOcupada(posicionLuciernaga));
        assertTrue(tablero.estaOcupada(posicionSaltador));
        assertFalse(tablero.estaOcupada(new Posicion(3, 3)));
    }

    @Test
    public void unMechBloqueaLaEmergenciaYRecibeUnPuntoDeDanio()
            throws IOException {

        File mapa = new File("src/main/mapas/mapaSinObstaculos.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());

        FaseEmergencia emergencia = new FaseEmergencia(
            new LectorEmergenciasJSON()
        );

        Posicion posicionEmergencia = new Posicion(1, 3);
        MechCombate mech = new MechCombate();

        tablero.posicionarUnidad(posicionEmergencia, mech);

        int vidaInicial = mech.vida();

        emergencia.spawnearVeks(
            tablero, "src/main/mapas/emergenciaTest.json"
        );

        assertEquals(vidaInicial - 1, mech.vida());
        assertTrue(tablero.unidadEstaEn(mech, posicionEmergencia));
        assertTrue(tablero.estaOcupada(new Posicion(4, 5)));
        assertTrue(tablero.estaOcupada(new Posicion(2, 6)));
    }

    @Test
    public void unVekTerrestreQueEmergeSobreAcidoQuedaContaminado() {
        // ARRANGE
        Tablero tablero = new Tablero();
        Posicion posicionAcido = new Posicion(1, 4);

        tablero.agregarCasilla(posicionAcido, new Casilla(new Acido()));
        Luciernaga luciernaga = new Luciernaga();

        // ACT
        tablero.emergerUnidad(posicionAcido, luciernaga);
        luciernaga.recibirDanio(1);

        // ASSERT
        assertTrue(tablero.unidadEstaEn(luciernaga, posicionAcido));
        assertEquals(1, luciernaga.vida());
    }
}