package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.fases.*;
import edu.fiuba.algo3.modelo.unidades.vek.*;
import edu.fiuba.algo3.repositorios.LectorEmergenciasJSON;

public class Test09IADeLosVek {

    @Test
    public void losVeksSeMuevenYAnuncianAtaquesYEmergencias() throws IOException {
        // ARRANGE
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

        LectorEmergencias lector = new LectorEmergenciasJSON();
        Map<Posicion, String> proximasEmergencias = lector.leer("src/main/mapas/emergenciaTest.json");
        FaseVek fase = new FaseVek();

        Set<Posicion> emergenciasEsperadas = Set.of(
                new Posicion(1, 3),
                new Posicion(4, 5),
                new Posicion(2, 6)
        );

        // ACT
        fase.ejecutar(tablero, turno, List.of(vek1, vek2), proximasEmergencias);

        // ASSERT
        assertFalse(tablero.estaOcupada(origenVek1));
        assertFalse(tablero.estaOcupada(origenVek2));
        assertTrue(tablero.unidadEstaEn(vek1, new Posicion(2, 3)));
        assertTrue(tablero.unidadEstaEn(vek2, new Posicion(7, 4)));
        assertEquals(emergenciasEsperadas, fase.posicionesEmergenciasAnunciadas());
        for (Posicion posicion : emergenciasEsperadas) {
            assertFalse(tablero.estaOcupada(posicion));
        }
        assertEquals(5, red.getEnergia());
    }
    
    @Test
    public void unaUnidadNoBloqueaSuPropioDisparoDesdeUnaPosicionHipoteticaNiEnElPrimerPaso() {
        // ARRANGE
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());
        Luciernaga luciernaga = new Luciernaga();
        Posicion posicionActual = new Posicion(3, 3);
        Posicion posicionHipoteticaAdyacente = new Posicion(3, 2);
        Posicion posicionEdificio = new Posicion(3, 6);

        tablero.posicionarUnidad(posicionActual, luciernaga);
        tablero.agregarCasilla(posicionEdificio, new Casilla(new Edificio(new RedElectrica())));

        // ACT & ASSERT
        assertTrue(luciernaga.puedeAtacarDesde(tablero, posicionActual, posicionHipoteticaAdyacente, posicionEdificio));
        assertTrue(tablero.unidadEstaEn(luciernaga, posicionActual));
        assertFalse(tablero.estaOcupada(posicionHipoteticaAdyacente));
    }

    @Test
    public void anteEmpateEntreEdificiosLaIAEligeElDeMenorFilaYLuegoMenorColumna() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        Turno turno = new Turno(tablero);

        Posicion edificioMenorFila = new Posicion(0, 4);
        Posicion edificioMayorFila = new Posicion(4, 0);
        tablero.agregarCasilla(edificioMenorFila, new Casilla(new Edificio(red)));
        tablero.agregarCasilla(edificioMayorFila, new Casilla(new Edificio(red)));

        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(0, 0), saltador);

        // ACT
        new FaseVek().ejecutar(tablero, turno, List.of(saltador), Map.of());

        // ASSERT
        assertEquals(List.of(edificioMenorFila), turno.posicionesAtaquesAnunciados());
    }
}
