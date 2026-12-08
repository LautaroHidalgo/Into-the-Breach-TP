package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.Terreno.Edificio.Edificio;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.fases.*;
import edu.fiuba.algo3.modelo.unidades.vek.*;
import edu.fiuba.algo3.repositorios.LectorEmergenciasJSON;

public class Test09IADeLosVek {

    @Test
    public void losVeksSeMuevenYAnuncianAtaquesYEmergencias()
            throws IOException {

        RedElectrica red = new RedElectrica();

        File mapa = new File("src/main/mapas/mapaSinObstaculos.csv");

        Tablero tablero = new Tablero(mapa, red);
        Turno turno = new Turno(tablero);

        Posicion posicionEdificio1 = new Posicion(2, 4);
        Posicion posicionEdificio2 = new Posicion(7, 3);

        tablero.agregarCasilla(posicionEdificio1, new Casilla(new Edificio(red)));
        tablero.agregarCasilla(posicionEdificio2, new Casilla(new Edificio(red)));

        Vek vek1 = new Saltador();
        Vek vek2 = new Saltador();

        Posicion origenVek1 = new Posicion(2, 0);
        Posicion origenVek2 = new Posicion(7, 7);

        tablero.posicionarUnidad(origenVek1, vek1);
        tablero.posicionarUnidad(origenVek2, vek2);

        Map<Vek, Posicion> veks = Map.of(vek1, origenVek1,vek2, origenVek2);

        LectorEmergencias lector = new LectorEmergenciasJSON();

        Map<Posicion, String> proximasEmergencias = lector.leer("src/main/mapas/emergenciaTest.json");

        FaseVek fase = new FaseVek();

        Set<Posicion> emergenciasEsperadas = Set.of(
            new Posicion(1, 3),
            new Posicion(4, 5),
            new Posicion(2, 6)
        );

        fase.ejecutar(tablero, turno, veks, proximasEmergencias);

        assertFalse(tablero.estaOcupada(origenVek1));
        assertFalse(tablero.estaOcupada(origenVek2));

        assertTrue(tablero.unidadEstaEn(vek1, new Posicion(2, 3)));
        assertTrue(tablero.unidadEstaEn(vek2, new Posicion(7, 4)));

        assertEquals(emergenciasEsperadas,fase.posicionesEmergenciasAnunciadas());

        for (Posicion posicion : emergenciasEsperadas) {
            assertFalse(tablero.estaOcupada(posicion));
        }

        assertEquals(5, red.getEnergia());
    }

    public void unaUnidadNoBloqueaSuPropioDisparoDesdeUnaPosicionHipotetica(){
        
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());

        Luciernaga luciernaga = new Luciernaga();
        Casilla edificio = new Casilla(new Edificio(new RedElectrica()));

        Posicion posicionLuciernaga = new Posicion(3, 2);
        Posicion posicionHipotetica = new Posicion(3, 0);
        Posicion posicionEdificio = new Posicion(3, 6);

        tablero.posicionarUnidad(posicionLuciernaga, luciernaga);
        tablero.agregarCasilla(posicionEdificio, edificio);

        assertTrue(luciernaga.puedeAtacarDesde(tablero, posicionLuciernaga, posicionHipotetica, posicionEdificio));

        assertTrue(tablero.unidadEstaEn(luciernaga, posicionLuciernaga));
        assertFalse(tablero.estaOcupada(posicionHipotetica));
    }
}
