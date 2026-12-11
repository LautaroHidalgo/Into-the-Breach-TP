package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import edu.fiuba.algo3.modelo.tablero.comandos.Comando;
import edu.fiuba.algo3.modelo.tablero.comandos.ComandoMoverSinDeshacer;
import edu.fiuba.algo3.modelo.tablero.comandos.SinMovimiento;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

public class Turno {
    private final Tablero tablero;
    private final List<Comando> movimientos = new ArrayList<>();
    private Comando estadoDeshacer = new SinMovimiento();
    private final Queue<Vek> ataquesAnunciados = new ArrayDeque<>();
    private int numeroActual = 1;

    public Turno(Tablero tablero) {
        this.tablero = tablero;
    }

    public void moverUnidad(Posicion origen, Posicion destino) {
        Comando movimiento = tablero.moverUnidad(origen, destino);
        movimientos.add(estadoDeshacer.registrarEnTurno(movimiento));
    }

    public void deshacerMovimiento(Posicion posicionActual) {
        Comando movimiento = buscarMovimientoEn(posicionActual);
        tablero.deshacerCon(movimiento, posicionActual);
        estadoDeshacer = new ComandoMoverSinDeshacer();
        movimientos.clear();
    }

    private Comando buscarMovimientoEn(Posicion posicionActual) {
        for (Comando comando : movimientos) {
            if (tablero.comandoCorrespondeA(comando, posicionActual)) {
                return comando;
            }
        }
        return estadoDeshacer;
    }

    public void anunciarAtaqueVek(Vek vek, Direccion direccion) {
        vek.anunciarAtaque(direccion);
        ataquesAnunciados.add(vek);
    }

    public void ejecutarAtaquesAnunciados() {
        while (!ataquesAnunciados.isEmpty()) {
            Vek vek = ataquesAnunciados.remove();
            vek.ejecutarAtaque(tablero);
        }
    }

    public void avanzarTurno() {
        movimientos.clear();
        estadoDeshacer = new SinMovimiento();
        ataquesAnunciados.clear();
        tablero.reiniciarTurnoDeUnidades();
        numeroActual++;
    }

    public int numeroActual() {
        return numeroActual;
    }

    public boolean deshacerDisponible() {
        return estadoDeshacer.permiteDeshacerEnElTurno();
    }

    public boolean puedeDeshacerMovimientoEn(Posicion posicionActual) {
        return deshacerDisponible() && buscarMovimientoEn(posicionActual).puedeDeshacerse();
    }

    public List<Posicion> posicionesAtaquesAnunciados() {
        List<Posicion> posiciones = new ArrayList<>();
        for (Vek vek : ataquesAnunciados) {
            vek.agregarPosicionAtaqueAnunciado(tablero, posiciones);
        }
        return posiciones;
    }
}