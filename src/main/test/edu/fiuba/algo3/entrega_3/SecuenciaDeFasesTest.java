package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.Edificio;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


public class SecuenciaDeFasesTest {

    private RedElectrica red;
    private Tablero tablero;
    private MechCombate mech;
    private final Posicion posicionMech = new Posicion(6, 1);
    private final Posicion edificio = new Posicion(2, 4);

    @BeforeEach
    public void setUp() {
        red = new RedElectrica();
        tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        tablero.agregarCasilla(edificio, new Casilla(new Edificio(red)));
        mech = new MechCombate();
        tablero.posicionarUnidad(posicionMech, mech);
    }

    private Partida partidaCon(List<Vek> veks, Map<Integer, Map<Posicion, String>> emergencias) {
        return new Partida(tablero, red, veks, emergencias);
    }

    @Test
    public void enLaFaseVekElJugadorNoPuedeMoverNiAtacar() {
        Partida partida = partidaCon(List.of(), Map.of());

        assertThrows(AccionNoPermitidaException.class,
                () -> partida.moverUnidad(posicionMech, new Posicion(6, 2)));
        assertThrows(AccionNoPermitidaException.class,
                () -> partida.atacar(posicionMech, new Posicion(5, 1)));
    }

    @Test
    public void alTerminarLaFaseVekLosVekYaActuaronYElJugadorPuedeMover() {
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(2, 0), saltador);
        Partida partida = partidaCon(List.of(saltador), Map.of());

        partida.avanzarFase();   // Fase Vek
        partida.moverUnidad(posicionMech, new Posicion(6, 2));

        assertTrue(tablero.unidadEstaEn(saltador, new Posicion(2, 3)));
        assertTrue(tablero.unidadEstaEn(mech, new Posicion(6, 2)));
    }

    @Test
    public void losAtaquesAnunciadosSeEjecutanRecienEnLaFaseDeResolucion() {
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(2, 3), saltador);   // pegado al edificio
        Partida partida = partidaCon(List.of(saltador), Map.of());

        partida.avanzarFase();   // Fase Vek: anuncia el ataque al edificio
        assertEquals(5, partida.energiaDeLaRed());
        partida.avanzarFase();   // termina la Fase del Jugador
        assertEquals(5, partida.energiaDeLaRed());
        partida.avanzarFase();   // Fase de Resolución

        assertEquals(4, partida.energiaDeLaRed());
    }

    @Test
    public void elNuevoVekSeAnunciaEnLaFaseVekYEmergeRecienEnLaEmergencia() {
        Posicion emergencia = new Posicion(5, 5);
        Partida partida = partidaCon(List.of(), Map.of(1, Map.of(emergencia, "Saltador")));

        partida.avanzarFase();   // Fase Vek
        assertEquals(Set.of(emergencia), partida.posicionesEmergenciasAnunciadas());
        partida.avanzarFase();   // Fase del Jugador
        partida.avanzarFase();   // Fase de Resolución
        assertFalse(tablero.estaOcupada(emergencia));
        partida.avanzarFase();   // Emergencia

        assertTrue(tablero.estaOcupada(emergencia));
    }

    @Test
    public void despuesDeLaEmergenciaEmpiezaElTurnoSiguienteConLaFaseVek() {
        Partida partida = partidaCon(List.of(), Map.of());

        for (int i = 0; i < 4; i++) {
            partida.avanzarFase();
        }

        assertEquals(2, partida.numeroDeTurno());
        assertThrows(AccionNoPermitidaException.class,
                () -> partida.moverUnidad(posicionMech, new Posicion(6, 2)));
    }

    @Test
    public void enLaResolucionYEnLaEmergenciaElJugadorNoPuedeMover() {
        Partida partida = partidaCon(List.of(), Map.of());
        partida.avanzarFase();   // Fase Vek
        partida.avanzarFase();   // Fase del Jugador -> queda en Resolución

        assertThrows(AccionNoPermitidaException.class,
                () -> partida.moverUnidad(posicionMech, new Posicion(6, 2)));

        partida.avanzarFase();   // Resolución -> queda en Emergencia

        assertThrows(AccionNoPermitidaException.class,
                () -> partida.moverUnidad(posicionMech, new Posicion(6, 2)));
    }

    @Test
    public void enLaFaseDelJugadorSePuedeMoverDeshacerYAtacar() {
        Posicion edificioAdyacente = new Posicion(5, 1);
        tablero.agregarCasilla(edificioAdyacente, new Casilla(new Edificio(red)));
        Partida partida = partidaCon(List.of(), Map.of());
        partida.avanzarFase();   // Fase Vek

        partida.moverUnidad(posicionMech, new Posicion(6, 3));
        partida.deshacerMovimiento(new Posicion(6, 3));
        partida.atacar(posicionMech, edificioAdyacente);

        assertTrue(tablero.unidadEstaEn(mech, posicionMech));
        assertEquals(4, partida.energiaDeLaRed());
    }

    @Test
    public void unVekQueEmergeActuaEnElTurnoSiguiente() {
        Partida partida = partidaCon(List.of(), Map.of(1, Map.of(new Posicion(2, 3), "Saltador")));
        for (int i = 0; i < 4; i++) {
            partida.avanzarFase();   // turno 1 completo: el Saltador emerge pegado al edificio
        }

        partida.avanzarFase();   // Fase Vek del turno 2
        partida.avanzarFase();   // Fase del Jugador
        partida.avanzarFase();   // Fase de Resolución

        assertEquals(4, partida.energiaDeLaRed());
    }
}
