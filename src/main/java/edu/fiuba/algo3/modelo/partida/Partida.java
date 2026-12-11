package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.fases.FaseEmergencia;
import edu.fiuba.algo3.modelo.fases.FaseVek;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.Turno;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Partida {

    private static final int CANTIDAD_DE_TURNOS = 5;

    private final Tablero tablero;
    private final RedElectrica redElectrica;
    private final Turno turno;
    private final List<Vek> veks;
    private final Map<Integer, Map<Posicion, String>> emergenciasPorTurno;
    private final FaseVek faseVek = new FaseVek();
    private final FaseEmergencia faseEmergencia = new FaseEmergencia();
    private EstadoPartida estado = new EnFaseVek();
    private ResultadoPartida resultado = ResultadoPartida.EN_CURSO;

    // El tablero ya viene con los Mechs y los Veks iniciales ubicados.
    // emergenciasPorTurno: para cada número de turno, dónde emerge cada Vek y de qué tipo.
    public Partida(Tablero tablero, RedElectrica redElectrica, List<Vek> veksIniciales,
                   Map<Integer, Map<Posicion, String>> emergenciasPorTurno) {
        this.tablero = tablero;
        this.redElectrica = redElectrica;
        this.turno = new Turno(tablero);
        this.veks = new ArrayList<>(veksIniciales);
        this.emergenciasPorTurno = emergenciasPorTurno;
    }

    //acciones

    public void avanzarFase() {
        estado = estado.avanzar(this);
    }

    public void moverUnidad(Posicion origen, Posicion destino) {
        estado.moverUnidad(this, origen, destino);
    }

    public void atacar(Posicion origen, Posicion objetivo) {
        estado.atacar(this, origen, objetivo);
    }

    public void deshacerMovimiento(Posicion posicionActual) {
        estado.deshacerMovimiento(this, posicionActual);
    }

    //información para la interfaz

    public ResultadoPartida resultado() {
        return resultado;
    }

    public int numeroDeTurno() {
        return turno.numeroActual();
    }

    public int energiaDeLaRed() {
        return redElectrica.getEnergia();
    }

    public int vekEliminados() {
        return (int) veks.stream().filter(vek -> !vek.estaViva()).count();
    }

    public Set<Posicion> posicionesEmergenciasAnunciadas() {
        return faseVek.posicionesEmergenciasAnunciadas();
    }

    public boolean deshacerDisponible() {
        return estado.deshacerDisponible(this);
    }

    public boolean unidadPuedeDeshacerEn(Posicion posicion) {
        return estado.puedeDeshacerMovimientoEn(this, posicion);
    }

    public List<Posicion> movimientosValidosDesde(Posicion origen) {
        return tablero.movimientosValidosDesde(origen);
    }

    public int cantidadTotalDeTurnos() {
        return CANTIDAD_DE_TURNOS;
    }

    public String terrenoEn(Posicion posicion) {
        return tablero.nombreTerrenoEn(posicion);
    }

    public boolean hayUnidadEn(Posicion posicion) {
        return tablero.estaOcupada(posicion);
    }

    public String unidadEn(Posicion posicion) {
        return tablero.nombreUnidadEn(posicion);
    }

    public int vidaUnidadEn(Posicion posicion) {
        return tablero.vidaUnidadEn(posicion);
    }

    public boolean estaContaminadaEn(Posicion posicion) {
        return tablero.unidadContaminadaEn(posicion);
    }

    public boolean unidadPuedeMoverseEn(Posicion posicion) {
        return tablero.unidadPuedeMoverseEn(posicion);
    }

    public boolean unidadPuedeAtacarEn(Posicion posicion) {
        return tablero.unidadPuedeAtacarEn(posicion);
    }

    public List<Posicion> objetivosValidosDesde(Posicion origen) {
        return tablero.objetivosValidosDesde(origen);
    }

    //lo que hace cada fase (solo lo usan los estados)

    void ejecutarFaseVek() {
        faseVek.ejecutar(tablero, turno, veks, emergenciasDelTurno());
    }

    void moverEnElTurno(Posicion origen, Posicion destino) {
        tablero.verificarQueHayMechEn(origen);
        turno.moverUnidad(origen, destino);
    }

    void atacarEnElTurno(Posicion origen, Posicion objetivo) {
        tablero.verificarQueHayMechEn(origen);
        tablero.atacarDesde(origen, objetivo);
    }

    void deshacerEnElTurno(Posicion posicionActual) {
        turno.deshacerMovimiento(posicionActual);
    }

    boolean deshacerDisponibleEnElTurno() {
        return turno.deshacerDisponible();
    }

    boolean puedeDeshacerEnElTurno(Posicion posicion) {
        return turno.puedeDeshacerMovimientoEn(posicion);
    }

    // Ejecuta los ataques anunciados y, al final de la resolución, verifica si terminó la partida.
    ResultadoPartida resolverAtaques() {
        turno.ejecutarAtaquesAnunciados();
        resultado = evaluarResultado();
        return resultado;
    }

    void ejecutarEmergencia() {
        veks.addAll(faseEmergencia.hacerEmerger(tablero, emergenciasDelTurno()));
        turno.avanzarTurno();
    }

    private Map<Posicion, String> emergenciasDelTurno() {
        return emergenciasPorTurno.getOrDefault(turno.numeroActual(), Map.of());
    }

    // Condiciones de fin la derrota se chequea primero: si la red llega a 0 en el último turno se pierde
    private ResultadoPartida evaluarResultado() {
        if (!redElectrica.estaActivo() || tablero.posicionesMechs().isEmpty()) {
            return ResultadoPartida.DERROTA;
        }
        if (turno.numeroActual() == CANTIDAD_DE_TURNOS) {
            return ResultadoPartida.VICTORIA;
        }
        return ResultadoPartida.EN_CURSO;
    }

    public List<Posicion> posicionesAtaquesAnunciados() {
        return turno.posicionesAtaquesAnunciados();
    }
}
