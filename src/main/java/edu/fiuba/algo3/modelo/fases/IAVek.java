package edu.fiuba.algo3.modelo.fases;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

public class IAVek {

    public void actuar(Vek vek, Posicion origen, Tablero tablero, Turno turno) {
        List<Posicion> posicionesPosibles = new ArrayList<>(tablero.movimientosValidosDesde(origen));
        posicionesPosibles.add(origen);
        posicionesPosibles.sort(
                Comparator.comparingInt(origen::distanciaACelda)
                        .thenComparing(Comparator.naturalOrder())
        );

        if (intentarAtacarEdificio(vek, origen, posicionesPosibles, tablero, turno)) {
            return;
        } else if (intentarAtacarMech(vek, origen, posicionesPosibles, tablero, turno)) {
            return;
        } else {
            acercarseAlEdificioMasCercano(origen, posicionesPosibles, tablero);
        }
    }

    private boolean intentarAtacarEdificio(Vek vek, Posicion origen, List<Posicion> opcionesDeMovimiento, Tablero tablero, Turno turno) {
        List<Posicion> posicionesEdificios = tablero.posicionesEdificios();
        return intentarAtacar(vek, origen, opcionesDeMovimiento, posicionesEdificios, tablero, turno);
    }

    private boolean intentarAtacarMech(Vek vek, Posicion origen, List<Posicion> opcionesDeMovimiento, Tablero tablero, Turno turno) {
        List<Posicion> posicionesMech = tablero.posicionesMechs();
        return intentarAtacar(vek, origen, opcionesDeMovimiento, posicionesMech, tablero, turno);
    }

    private boolean intentarAtacar(Vek vek, Posicion origen, List<Posicion> opcionesDeMovimiento, List<Posicion> objetivos, Tablero tablero, Turno turno) {
        for (Posicion objetivo : objetivos) {
            for (Posicion posicion : opcionesDeMovimiento) {
                if (vek.puedeAtacarDesde(tablero, origen, posicion, objetivo)) {
                    moverSiEsNecesario(origen, posicion, tablero);
                    turno.anunciarAtaqueVek(vek, posicion.direccionHacia(objetivo));
                    return true;
                }
            }
        }
        return false;
    }

    private void acercarseAlEdificioMasCercano(Posicion origen, List<Posicion> posiciones, Tablero tablero) {
        List<Posicion> edificios = tablero.posicionesEdificios();

        if (edificios.isEmpty()) {
            return;
        }

        Posicion edificio = masCercanaA(origen, edificios);
        Posicion destino = masCercanaA(edificio, posiciones);

        moverSiEsNecesario(origen, destino, tablero);
    }

    private Posicion masCercanaA(Posicion referencia, List<Posicion> posiciones) {
        Posicion masCercana = posiciones.get(0);
        for (Posicion posicion : posiciones) {
            if (posicion.distanciaACelda(referencia) < masCercana.distanciaACelda(referencia)) {
                masCercana = posicion;
            }
        }
        return masCercana;
    }

    private void moverSiEsNecesario(Posicion origen, Posicion destino, Tablero tablero) {
        if (!origen.equals(destino)) {
            tablero.moverUnidad(origen, destino);
        }
    }
}