package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Acido;
import edu.fiuba.algo3.modelo.casilla.terrenos.Agua;
import edu.fiuba.algo3.modelo.casilla.terrenos.Montania;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ConsultasDeInterfazTest {

    @Test
    public void partidaInformaTerrenosEstadoDeEdificioUnidadVidaContaminacionAccionesYObjetivosValidos() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        Posicion posEdificio = new Posicion(1, 2);
        Posicion posAcido = new Posicion(1, 1);
        Posicion posAgua = new Posicion(2, 1);
        Posicion posMontania = new Posicion(7, 7);
        Posicion posInicialMech = new Posicion(0, 1);

        tablero.agregarCasilla(posEdificio, new Casilla(new Edificio(red)));
        tablero.agregarCasilla(posAcido, new Casilla(new Acido()));
        tablero.agregarCasilla(posAgua, new Casilla(new Agua()));
        tablero.agregarCasilla(posMontania, new Casilla(new Montania()));

        tablero.posicionarUnidad(posInicialMech, new MechCombate());
        Partida partida = new Partida(tablero, red, List.of(), Map.of());
        partida.avanzarFase(); // Entra a Fase del Jugador

        // ASSERT inicial (terrenos, unidad sana, disponible para mover y atacar)
        assertEquals(5, partida.cantidadTotalDeTurnos());
        assertEquals("Suelo", partida.terrenoEn(posInicialMech));
        assertEquals("Edificio", partida.terrenoEn(posEdificio));
        assertEquals("Acido", partida.terrenoEn(posAcido));
        assertEquals("Agua", partida.terrenoEn(posAgua));
        assertEquals("Montania", partida.terrenoEn(posMontania));

        assertTrue(partida.hayUnidadEn(posInicialMech));
        assertEquals("MechCombate", partida.unidadEn(posInicialMech));
        assertEquals(3, partida.vidaUnidadEn(posInicialMech));
        assertFalse(partida.estaContaminadaEn(posInicialMech));
        assertTrue(partida.unidadPuedeMoverseEn(posInicialMech));
        assertTrue(partida.unidadPuedeAtacarEn(posInicialMech));

        // ACT & ASSERT - Se mueve al Ácido: queda contaminado, ya no puede moverse, pero sí atacar adyacentes
        partida.moverUnidad(posInicialMech, posAcido);
        assertFalse(partida.hayUnidadEn(posInicialMech));
        assertEquals("", partida.unidadEn(posInicialMech));
        assertTrue(partida.estaContaminadaEn(posAcido));
        assertFalse(partida.unidadPuedeMoverseEn(posAcido));
        assertTrue(partida.unidadPuedeAtacarEn(posAcido));
        assertEquals(
                List.of(new Posicion(0, 1), new Posicion(1, 0), new Posicion(1, 2), new Posicion(2, 1)),
                partida.objetivosValidosDesde(posAcido)
        );

        // Ataca al edificio: el edificio pasa a verse como EdificioDestruido y el Mech queda agotado sin objetivos
        partida.atacar(posAcido, posEdificio);
        assertEquals("EdificioDestruido", partida.terrenoEn(posEdificio));
        assertFalse(partida.unidadPuedeAtacarEn(posAcido));
        assertEquals(List.of(), partida.objetivosValidosDesde(posAcido));
    }
}