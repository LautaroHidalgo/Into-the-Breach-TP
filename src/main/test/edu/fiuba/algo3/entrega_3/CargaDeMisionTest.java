package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.excepciones.TableroInvalidoException;
import edu.fiuba.algo3.repositorios.CargadorPartidaJSON;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class CargaDeMisionTest {

    @Test
    public void seCargaUnaPartidaCompletaDesdeElMapaPredefinidoConTerrenosUnidadesYEmergenciasPorTurno() {
        // ARRANGE
        CargadorPartidaJSON cargador = new CargadorPartidaJSON();

        // ACT
        Partida partida = cargador.cargar("src/main/mapas/misionInicial.json");

        // ASSERT
        assertEquals(1, partida.numeroDeTurno());
        assertEquals(5, partida.energiaDeLaRed());
        assertEquals("Montania", partida.terrenoEn(new Posicion(0, 0)));
        assertEquals("Edificio", partida.terrenoEn(new Posicion(2, 1)));
        assertEquals("Agua", partida.terrenoEn(new Posicion(1, 3)));
        assertEquals("Acido", partida.terrenoEn(new Posicion(3, 2)));

        assertEquals("MechCombate", partida.unidadEn(new Posicion(5, 3)));
        assertEquals("MechCanon", partida.unidadEn(new Posicion(5, 4)));
        assertEquals("MechArtilleria", partida.unidadEn(new Posicion(6, 3)));
        assertEquals("Saltador", partida.unidadEn(new Posicion(0, 1)));
        assertEquals("Luciernaga", partida.unidadEn(new Posicion(0, 6)));
        assertEquals("Avispon", partida.unidadEn(new Posicion(0, 4)));

        partida.avanzarFase();
        assertEquals(
                List.of(new Posicion(2, 1), new Posicion(2, 6), new Posicion(2, 6)),
                partida.posicionesAtaquesAnunciados()
        );
        assertEquals(
                Set.of(new Posicion(0, 2), new Posicion(0, 5)),
                partida.posicionesEmergenciasAnunciadas()
        );

        partida.avanzarFase();
        partida.avanzarFase();
        partida.avanzarFase();
        assertEquals(2, partida.numeroDeTurno());
        assertEquals("Saltador", partida.unidadEn(new Posicion(0, 2)));
        assertEquals("Luciernaga", partida.unidadEn(new Posicion(0, 5)));
    }

    @Test
    public void unaCasillaDeMontaniaOEdificioSeRechazaComoCasillaDeEmergenciaAlValidarElMapa() {
        // ARRANGE
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaMisionInicial.csv"), new RedElectrica());

        // ACT & ASSERT
        assertThrows(TableroInvalidoException.class,
                () -> tablero.verificarCasillaValidaParaEmergencia(new Posicion(0, 0)));
        assertThrows(TableroInvalidoException.class,
                () -> tablero.verificarCasillaValidaParaEmergencia(new Posicion(2, 1)));
    }
}