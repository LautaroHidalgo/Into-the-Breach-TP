package edu.fiuba.algo3.modelo.Tablero;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.File;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.casilla.terrenos.Agua;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.vek.Saltador;

public class MovimientoUnidadTest {


    @Test
    public void unVekTerrestreNoPuedeFinalizarSuMovimientoEnAgua() {
        Tablero tablero = new Tablero(new File("src/main/mapas/mapaSinObstaculos.csv"), new RedElectrica());

        Saltador saltador = new Saltador();
        Casilla agua = new Casilla(new Agua());

        Posicion posicionSaltador = new Posicion(3, 0);
        Posicion posicionAgua = new Posicion(3, 1);

        tablero.posicionarUnidad(posicionSaltador, saltador);
        tablero.agregarCasilla(posicionAgua, agua);

        assertFalse(tablero.movimientosValidosDesde(posicionSaltador)
                .contains(posicionAgua));
    }
}
