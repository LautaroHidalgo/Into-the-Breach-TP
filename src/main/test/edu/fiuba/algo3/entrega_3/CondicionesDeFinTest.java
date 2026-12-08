package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Suelo;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.partida.ResultadoPartida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;
import edu.fiuba.algo3.modelo.unidades.mech.MechArtilleria;
import edu.fiuba.algo3.modelo.unidades.mech.MechCanon;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


public class CondicionesDeFinTest {

    private RedElectrica red;
    private Tablero tablero;
    private final Posicion edificio = new Posicion(2, 4);

    @BeforeEach
    public void setUp() {
        red = new RedElectrica();
        tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        tablero.agregarCasilla(edificio, new Casilla(new Edificio(red)));
    }

    private void jugarTurnosCompletos(Partida partida, int cantidad) {
        for (int i = 0; i < 4 * cantidad; i++) {
            partida.avanzarFase();
        }
    }

    private void jugarHastaLaResolucion(Partida partida) {
        for (int i = 0; i < 3; i++) {
            partida.avanzarFase();
        }
    }

    @Test
    public void alCompletarLosCincoTurnosConLaRedActivaSeGana() {
        tablero.posicionarUnidad(new Posicion(6, 1), new MechCombate());
        Partida partida = new Partida(tablero, red, List.of(), Map.of());

        jugarTurnosCompletos(partida, 4);
        jugarHastaLaResolucion(partida);

        assertEquals(ResultadoPartida.VICTORIA, partida.resultado());
        assertEquals(5, partida.energiaDeLaRed());
        assertThrows(AccionNoPermitidaException.class, partida::avanzarFase);
    }

    @Test
    public void antesDeTerminarElQuintoTurnoLaPartidaSigueEnCurso() {
        tablero.posicionarUnidad(new Posicion(6, 1), new MechCombate());
        Partida partida = new Partida(tablero, red, List.of(), Map.of());

        jugarTurnosCompletos(partida, 4);

        assertEquals(ResultadoPartida.EN_CURSO, partida.resultado());
        assertEquals(5, partida.numeroDeTurno());
    }

    @Test
    public void siLaRedElectricaLlegaACeroSePierde() {
        red.restarEnergia(4);
        tablero.posicionarUnidad(new Posicion(6, 1), new MechCombate());
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(2, 3), saltador);   // pegado al edificio
        Partida partida = new Partida(tablero, red, List.of(saltador), Map.of());

        jugarHastaLaResolucion(partida);

        assertEquals(ResultadoPartida.DERROTA, partida.resultado());
        assertEquals(0, partida.energiaDeLaRed());
        assertThrows(AccionNoPermitidaException.class, partida::avanzarFase);
    }

    @Test
    public void siLosTresMechsSonDestruidosSePierde() {
        Posicion posicionCombate = new Posicion(6, 1);
        Posicion posicionCanon = new Posicion(6, 6);
        tablero.posicionarUnidad(posicionCombate, new MechCombate());
        tablero.posicionarUnidad(posicionCanon, new MechCanon());
        MechArtilleria ultimo = new MechArtilleria();
        tablero.posicionarUnidad(new Posicion(5, 2), ultimo);
        tablero.atacar(posicionCombate, 3);   // dos Mechs ya destruidos
        tablero.atacar(posicionCanon, 3);
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(5, 4), saltador);
        tablero.agregarCasilla(edificio, new Casilla(new Suelo()));   // sin edificios: el Vek va por el Mech
        Partida partida = new Partida(tablero, red, List.of(saltador), Map.of());

        jugarHastaLaResolucion(partida);

        assertFalse(ultimo.estaViva());
        assertEquals(ResultadoPartida.DERROTA, partida.resultado());
    }

    @Test
    public void siLaRedLlegaACeroEnElUltimoTurnoSePierdeAunqueSeHayanCompletadoLosTurnos() {
        red.restarEnergia(4);
        tablero.posicionarUnidad(new Posicion(6, 1), new MechCombate());
        Partida partida = new Partida(tablero, red, List.of(),
                Map.of(4, Map.of(new Posicion(2, 3), "Saltador")));   // emerge pegado al edificio

        jugarTurnosCompletos(partida, 4);
        assertEquals(1, partida.energiaDeLaRed());
        jugarHastaLaResolucion(partida);

        assertEquals(ResultadoPartida.DERROTA, partida.resultado());
    }

    @Test
    public void alTerminarSeInformanLosVekEliminadosYLaRedFinal() {
        Posicion posicionMech = new Posicion(5, 1);
        MechCombate mech = new MechCombate();
        tablero.posicionarUnidad(posicionMech, mech);
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(5, 2), saltador);
        Partida partida = new Partida(tablero, red, List.of(saltador), Map.of());
        partida.avanzarFase();   // Fase Vek: el Saltador anuncia su ataque
        partida.atacar(posicionMech, tablero.posicionDe(saltador));   // el Puño lo mata

        partida.avanzarFase();   // termina la Fase del Jugador
        partida.avanzarFase();   // Resolución: el Saltador muerto no ataca
        jugarTurnosCompletos(partida, 4);   // Emergencia del turno 1 hasta la Resolución del turno 5

        assertEquals(ResultadoPartida.VICTORIA, partida.resultado());
        assertEquals(1, partida.vekEliminados());
        assertEquals(5, partida.energiaDeLaRed());
        assertEquals(3, mech.vida());
    }
}
