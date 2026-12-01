package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.fases.*;
import edu.fiuba.algo3.repositorios.LectorEmergenciasJSON;

public class EmergenciaTest {
    
    @Test
    public void losVeksEmergenEnLasPosicionesDefinidasEnElJSON()
            throws IOException {

        File mapa = new File("src/main/mapas/mapaSinObstaculos.csv");
        Tablero tablero = new Tablero(mapa, new RedElectrica());

        Emergencia emergencia = new Emergencia(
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
}