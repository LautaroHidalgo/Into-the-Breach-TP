package edu.fiuba.algo3.modelo.unidades;

import java.util.List;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.terrenos.Terreno;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.comandos.*;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;
import edu.fiuba.algo3.modelo.unidades.estadosalud.*;
import edu.fiuba.algo3.modelo.unidades.estadoturno.Disponible;
import edu.fiuba.algo3.modelo.unidades.estadoturno.EstadoTurno;

public abstract class Unidad {
    public static final int DANIO_COLISION = 1;
    private static final int DANIO_EMERGENCIA = 1;

    private int vida;
    private final int movimientos;
    private EstadoSalud estadoSalud = new Sano();
    private EstadoTurno estadoTurno = new Disponible();
    private final Desplazamiento desplazamiento;

    protected Unidad(int vida, int movimientos, Desplazamiento desplazamiento) {
        this.vida = vida;
        this.movimientos = movimientos;
        this.desplazamiento = desplazamiento;
    }

    public void recibirDanio(int cantidad) {
        vida = Math.max(0, vida - estadoSalud.calcularDanio(cantidad));
    }

    public void recibirContaminacion() {
        estadoSalud = estadoSalud.contaminar();
    }

    public boolean estaViva() {
        return vida > 0;
    }

    public Unidad sobreviviente() {
        return estaViva() ? this : new SinUnidad();
    }

    public void atacar(Posicion origen, Posicion objetivo, Tablero tablero) {
        throw new AccionNoPermitidaException("No hay una unidad que pueda atacar en " + origen);
    }

    public void terminarEnAcido() {
        desplazamiento.terminarEnAcido(this);
    }

    public void terminarEnAgua() {
        desplazamiento.terminarEnAgua(this);
    }

    public boolean puedeAtacarDesdeElAgua() {
        return desplazamiento.puedeAtacarDesdeElAgua();
    }

    public void caerAlAgua() {
    }

    protected void morir() {
        vida = 0;
    }

    public boolean ocupaCasilla() {
        return true;
    }

    public void serEmpujada(Casilla origen, Casilla destino) {
        destino.recibirUnidadEmpujada(this, origen);
    }

    public void chocarCon(Unidad empujada, Casilla origen, Casilla destino) {
        empujada.recibirDanio(DANIO_COLISION);
        recibirDanio(DANIO_COLISION);
    }

    public Comando moverseEntre(Casilla origen, Casilla destino) {
        Comando comando = new ComandoMover(this, origen, destino, this.estadoSalud);
        comando.ejecutar();
        return comando;
    }

    public void registrarMovimiento() {
        estadoTurno = estadoTurno.registrarMovimiento();
    }

    public void deshacerMovimiento() {
        estadoTurno = estadoTurno.deshacerMovimiento();
    }

    public void deshacerMovimiento(EstadoSalud estadoSaludPrevio) {
        deshacerMovimiento();
        estadoSalud = estadoSaludPrevio;
    }

    public void reiniciarTurno() {
        estadoTurno = new Disponible();
    }

    public void verificarQuePuedeAtacar() {
        estadoTurno.verificarQuePuedeAtacar();
    }

    public void registrarAtaque() {
        estadoTurno = estadoTurno.registrarAtaque();
    }

    public int vida() {
        return vida;
    }

    public boolean puedeRecorrer(int movimientos) {
        return movimientos <= this.movimientos;
    }

    public void recibirDanioPorColision() {
        recibirDanio(DANIO_COLISION);
    }

    public void recibirDanioPorEmergencia() {
        recibirDanio(DANIO_EMERGENCIA);
    }

    public void verificarControlablePorJugador() {
        throw new AccionNoPermitidaException("Solo se pueden controlar unidades Mech");
    }

    public void agregarPosicionDeMech(Posicion posicion, List<Posicion> posiciones) {
    }

    public boolean puedeTransitar(Terreno terreno){
        return this.desplazamiento.puedeTransitar(terreno);
    };

    public boolean puedePosicionarse(Terreno terreno){
        return this.desplazamiento.puedePosicionarse(terreno);
    };

    public boolean puedeSobrevolarUnidades() {
        return desplazamiento.puedeSobrevolarUnidades();
    }

    public abstract String nombre();

    public boolean estaContaminada() {
        return estadoSalud.estaContaminado();
    }

    public boolean puedeMoverseEnTurno() {
        return estadoTurno.puedeMoverse();
    }

    public boolean puedeAtacarEnTurno() {
        return estadoTurno.puedeAtacar();
    }

    public boolean puedeDeshacerEnTurno() {
        return estadoTurno.puedeDeshacer();
    }

    public boolean alcanzaObjetivo(Tablero tablero, Posicion origen, Posicion objetivo) {
        return false;
    }
}