
package edu.fiuba.algo3.modelo.fases;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.Posicion;


public class EmergenciaTest {


    @Test
    public void enFaseEmergenciaApareceUnVekEnLaCasillaMarcada() {
        Emergencia emergencia = new Emergencia();
        emergencia.spawnearVeks();

        List<Posicion> posicionesEsperadas = new ArrayList<>();

        Posicion posicionAvispon = new Posicion(0, 0);
        Posicion posicionLuciernaga = new Posicion(0, 0);
        Posicion posicionSaltador = new Posicion(0, 0);

        posicionesEsperadas.add(posicionAvispon);
        posicionesEsperadas.add(posicionLuciernaga);
        posicionesEsperadas.add(posicionSaltador);

        
    }

}
