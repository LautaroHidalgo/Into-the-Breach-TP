package edu.fiuba.algo3.modelo.unidades;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.File;
import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.Edificio;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.*;

public class UnidadDeCombateTest {
    
    @Test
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
