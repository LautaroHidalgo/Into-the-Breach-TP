package edu.fiuba.algo3.entrega_3;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.partida.ResultadoPartida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mech.MechArtilleria;
import edu.fiuba.algo3.modelo.unidades.mech.MechCanon;
import edu.fiuba.algo3.modelo.unidades.mech.MechCombate;
import edu.fiuba.algo3.modelo.unidades.vek.Avispon;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;
import org.junit.jupiter.api.Test;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;

import java.io.File;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class JuegoTerminadoIntegracionTest {

    @Test
    public void elAvisponVuelaPorEncimaDeMontaniasYUnidadesParaAtacarUnEdificio() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        Posicion edificio = new Posicion(0, 4);

        tablero.agregarCasilla(edificio, new Casilla(new Edificio(red)));
        tablero.agregarCasilla(new Posicion(0, 1), new Casilla(new Montania()));
        tablero.agregarCasilla(new Posicion(1, 0), new Casilla(new Montania()));
        tablero.posicionarUnidad(new Posicion(0, 2), new MechCombate());

        Avispon avispon = new Avispon();
        tablero.posicionarUnidad(new Posicion(0, 0), avispon);
        Partida partida = new Partida(tablero, red, List.of(avispon), Map.of());

        // ACT
        partida.avanzarFase();

        // ASSERT
        assertTrue(tablero.unidadEstaEn(avispon, new Posicion(0, 3)));
        assertEquals(List.of(edificio), partida.posicionesAtaquesAnunciados());
    }

    @Test
    public void losVekTerrestresNoTerminanSuMovimientoEnAguaNiEnAcidoPeroElAvisponSi() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        Posicion edificio = new Posicion(2, 4);
        Posicion agua = new Posicion(2, 3);
        Posicion acido = new Posicion(2, 2);

        tablero.agregarCasilla(edificio, new Casilla(new Edificio(red)));
        tablero.agregarCasilla(agua, new Casilla(new Agua()));
        tablero.agregarCasilla(acido, new Casilla(new Acido()));
        tablero.agregarCasilla(new Posicion(1, 4), new Casilla(new Montania()));
        tablero.agregarCasilla(new Posicion(3, 4), new Casilla(new Montania()));
        tablero.agregarCasilla(new Posicion(2, 5), new Casilla(new Montania()));
        tablero.posicionarUnidad(new Posicion(7, 7), new MechCombate());

        Saltador saltador = new Saltador();
        Avispon avispon = new Avispon();
        tablero.posicionarUnidad(new Posicion(2, 0), saltador);
        tablero.posicionarUnidad(new Posicion(0, 3), avispon);

        Partida partida = new Partida(tablero, red, List.of(saltador, avispon), Map.of());

        // ACT
        partida.avanzarFase();

        // ASSERT
        assertTrue(saltador.estaViva());
        assertFalse(tablero.unidadEstaEn(saltador, agua));
        assertFalse(tablero.unidadEstaEn(saltador, acido));
        assertTrue(tablero.unidadEstaEn(avispon, agua));
        assertEquals(List.of(edificio), partida.posicionesAtaquesAnunciados());
    }

    @Test
    public void laIADelVekRespetaElOrdenDePrioridadesEntreAcercarseAtacarEdificioYAtacarMech() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        Posicion edificioLejano = new Posicion(0, 7);
        tablero.agregarCasilla(edificioLejano, new Casilla(new Edificio(red)));

        Saltador saltador = new Saltador();
        MechCanon mech = new MechCanon();
        tablero.posicionarUnidad(new Posicion(0, 0), saltador);
        tablero.posicionarUnidad(new Posicion(3, 3), mech);

        Partida partida = new Partida(tablero, red, List.of(saltador), Map.of());

        // ACT & ASSERT
        partida.avanzarFase();
        assertTrue(tablero.unidadEstaEn(saltador, new Posicion(0, 3)));
        assertEquals(List.of(), partida.posicionesAtaquesAnunciados());

        partida.moverUnidad(new Posicion(3, 3), new Posicion(1, 3));
        for (int i = 0; i < 4; i++) {
            partida.avanzarFase();
        }
        assertTrue(tablero.unidadEstaEn(saltador, new Posicion(0, 6)));
        assertEquals(List.of(edificioLejano), partida.posicionesAtaquesAnunciados());

        for (int i = 0; i < 4; i++) {
            partida.avanzarFase();
        }
        assertEquals(4, partida.energiaDeLaRed());
        assertEquals(List.of(new Posicion(1, 3)), partida.posicionesAtaquesAnunciados());
    }

    @Test
    public void partidaCompletaDeCincoTurnosConArtilleriaAguaAcidoDeshacerEmergenciaBloqueadaYColisionContaminada() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);

        tablero.agregarCasilla(new Posicion(2, 4), new Casilla(new Edificio(red)));
        tablero.agregarCasilla(new Posicion(3, 3), new Casilla(new Agua()));
        tablero.agregarCasilla(new Posicion(5, 3), new Casilla(new Acido()));
        tablero.agregarCasilla(new Posicion(4, 4), new Casilla(new Acido()));
        tablero.agregarCasilla(new Posicion(2, 7), new Casilla(new Acido()));
        tablero.agregarCasilla(new Posicion(1, 7), new Casilla(new Montania()));

        MechCombate mechCombate = new MechCombate();
        MechCanon mechCanon = new MechCanon();
        MechArtilleria mechArtilleria = new MechArtilleria();
        tablero.posicionarUnidad(new Posicion(5, 2), mechCombate);
        tablero.posicionarUnidad(new Posicion(3, 5), mechCanon);
        tablero.posicionarUnidad(new Posicion(1, 6), mechArtilleria);

        Saltador saltadorInicial = new Saltador();
        tablero.posicionarUnidad(new Posicion(2, 0), saltadorInicial);

        Map<Integer, Map<Posicion, String>> emergencias = Map.of(
                1, Map.of(
                        new Posicion(5, 1), "Saltador",
                        new Posicion(4, 6), "Luciernaga"
                )
        );
        Partida partida = new Partida(tablero, red, List.of(saltadorInicial), emergencias);

        // ACT
        partida.avanzarFase(); // Fase Vek T1 -> Fase del Jugador T1
        partida.moverUnidad(new Posicion(5, 2), new Posicion(5, 3));
        partida.deshacerMovimiento(new Posicion(5, 3));
        partida.moverUnidad(new Posicion(5, 2), new Posicion(5, 1));
        partida.atacar(new Posicion(1, 6), new Posicion(1, 3));

        for (int i = 0; i < 4; i++) {
            partida.avanzarFase();
        }

        partida.moverUnidad(new Posicion(3, 5), new Posicion(2, 5));
        partida.atacar(new Posicion(2, 5), new Posicion(2, 6));
        partida.moverUnidad(new Posicion(1, 6), new Posicion(3, 5));
        partida.atacar(new Posicion(3, 5), new Posicion(3, 7));

        for (int i = 0; i < 14; i++) {
            partida.avanzarFase();
        }

        // ASSERT
        assertEquals(ResultadoPartida.VICTORIA, partida.resultado());
        assertEquals(5, partida.energiaDeLaRed());
        assertEquals(2, partida.vekEliminados());
        assertEquals(2, mechCombate.vida());
    }



    // Casos borde

    @Test
    public void matarDeUnGolpeAUnVekDelanteDeUnEdificioNoEmpujaSuCadaverContraElEdificio() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        tablero.agregarCasilla(new Posicion(2, 4), new Casilla(new Edificio(red)));

        MechCombate mech = new MechCombate();
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(4, 2), mech);
        tablero.posicionarUnidad(new Posicion(2, 0), saltador);

        Partida partida = new Partida(tablero, red, List.of(saltador), Map.of());

        // ACT
        partida.avanzarFase();
        partida.moverUnidad(new Posicion(4, 2), new Posicion(2, 2));
        partida.atacar(new Posicion(2, 2), new Posicion(2, 3));

        // ASSERT
        assertFalse(saltador.estaViva());
        assertEquals(1, partida.vekEliminados());
        assertEquals(5, partida.energiaDeLaRed());
    }

    @Test
    public void intentarDeshacerUnMechQueYaAtacoNoConsumeElDeshacerDelTurnoParaOtroMech() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        MechCombate mechA = new MechCombate();
        MechCanon mechB = new MechCanon();
        tablero.posicionarUnidad(new Posicion(4, 1), mechA);
        tablero.posicionarUnidad(new Posicion(6, 1), mechB);

        Partida partida = new Partida(tablero, red, List.of(), Map.of());
        partida.avanzarFase();

        // ACT
        partida.moverUnidad(new Posicion(4, 1), new Posicion(4, 2));
        partida.moverUnidad(new Posicion(6, 1), new Posicion(6, 2));
        partida.atacar(new Posicion(4, 2), new Posicion(4, 3));

        // ASSERT
        assertThrows(AccionNoPermitidaException.class,
                () -> partida.deshacerMovimiento(new Posicion(4, 2)));
        assertTrue(partida.deshacerDisponible());

        partida.deshacerMovimiento(new Posicion(6, 2));
        assertTrue(tablero.unidadEstaEn(mechB, new Posicion(6, 1)));
        assertFalse(partida.deshacerDisponible());
    }

    @Test
    public void unVekConUnoDeVidaEmpujadoSobreUnaEmergenciaLaBloqueaMuereYElBloqueadoNoSumaComoEliminado() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        Posicion casillaEmergencia = new Posicion(3, 3);

        MechCanon mechCanon = new MechCanon();
        Saltador saltador = new Saltador();
        tablero.posicionarUnidad(new Posicion(3, 1), mechCanon);
        tablero.posicionarUnidad(new Posicion(3, 3), saltador);

        Partida partida = new Partida(tablero, red, List.of(saltador),
                Map.of(1, Map.of(casillaEmergencia, "Luciernaga")));

        // ACT: el Saltador se acerca 1 paso a (3, 2); el Cañón lo deja en 1 de vida y lo empuja a la emergencia (3, 3)
        partida.avanzarFase();
        partida.atacar(new Posicion(3, 1), new Posicion(3, 2));
        partida.avanzarFase();
        partida.avanzarFase();
        partida.avanzarFase(); // Emergencia

        // ASSERT: el Saltador murió bloqueando, la Luciérnaga no emergió y solo cuenta 1 Vek eliminado
        assertFalse(saltador.estaViva());
        assertFalse(tablero.estaOcupada(casillaEmergencia));
        assertEquals(1, partida.vekEliminados());
    }

    @Test
    public void artilleriaDisparaSobreMontaniaSinDaniarAlEmpujadoFueraDelTableroYDaniandoAmbosEnChoque() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        tablero.agregarCasilla(new Posicion(0, 4), new Casilla(new Edificio(red)));
        tablero.agregarCasilla(new Posicion(1, 4), new Casilla(new Montania()));
        tablero.agregarCasilla(new Posicion(0, 5), new Casilla(new Montania()));
        tablero.agregarCasilla(new Posicion(3, 3), new Casilla(new Montania()));

        Saltador vekEnBorde = new Saltador();
        MechArtilleria artilleria = new MechArtilleria();
        MechCombate mechEmpujado = new MechCombate();
        MechCanon mechObstaculo = new MechCanon();

        tablero.posicionarUnidad(new Posicion(0, 3), vekEnBorde);
        tablero.posicionarUnidad(new Posicion(5, 3), artilleria);
        tablero.posicionarUnidad(new Posicion(1, 2), mechEmpujado);
        tablero.posicionarUnidad(new Posicion(1, 1), mechObstaculo);

        Partida partida = new Partida(tablero, red, List.of(vekEnBorde), Map.of());

        // ACT
        partida.avanzarFase();
        partida.atacar(new Posicion(5, 3), new Posicion(1, 3));

        // ASSERT
        assertTrue(tablero.unidadEstaEn(vekEnBorde, new Posicion(0, 3)));
        assertEquals(2, vekEnBorde.vida());
        assertTrue(tablero.unidadEstaEn(mechEmpujado, new Posicion(1, 2)));
        assertTrue(tablero.unidadEstaEn(mechObstaculo, new Posicion(1, 1)));
        assertEquals(2, mechEmpujado.vida());
        assertEquals(2, mechObstaculo.vida());
    }

    @Test
    public void siElUltimoMechMuereEnLaResolucionDelQuintoTurnoEsDerrotaYLaPartidaBloqueaAcciones() {
        // ARRANGE
        RedElectrica red = new RedElectrica();
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), red);
        MechArtilleria ultimoMech = new MechArtilleria();
        tablero.posicionarUnidad(new Posicion(4, 4), ultimoMech);

        Partida partida = new Partida(tablero, red, List.of(),
                Map.of(4, Map.of(new Posicion(4, 3), "Saltador")));

        // ACT
        for (int i = 0; i < 19; i++) {
            partida.avanzarFase();
        }

        // ASSERT
        assertFalse(ultimoMech.estaViva());
        assertEquals(5, partida.energiaDeLaRed());
        assertEquals(ResultadoPartida.DERROTA, partida.resultado());
        assertThrows(AccionNoPermitidaException.class, partida::avanzarFase);
        assertThrows(AccionNoPermitidaException.class,
                () -> partida.moverUnidad(new Posicion(4, 4), new Posicion(4, 5)));
    }
}