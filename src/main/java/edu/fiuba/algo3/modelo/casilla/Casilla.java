package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.casilla.terrenos.Terreno;
import java.util.List;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.comandos.*;
import edu.fiuba.algo3.modelo.tablero.excepciones.AccionNoPermitidaException;
import edu.fiuba.algo3.modelo.unidades.SinUnidad;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

public class Casilla {
    private Terreno terreno;
    private Unidad unidad = new SinUnidad();

    public Casilla(Terreno terreno) {
        this.terreno = terreno;
    }

    public boolean esIgual(Casilla otraCasilla) {
        return otraCasilla.compararme(terreno);
    }

    private boolean compararme(Terreno otroTerreno) {
        return terreno.esIgual(otroTerreno);
    }

    public void recibirUnidad(Unidad unidadRecibida) {
        this.unidad = unidadRecibida;
    }

    public boolean puedeRecibirUnidad(Unidad unidadRecibida) {
        return esTransitable(unidadRecibida)  && 
            (!ocupada() || unidadRecibida.puedeSobrevolarUnidades());
    }

    public boolean esTransitable(Unidad unidadRecibida) {
        return unidadRecibida.puedeTransitar(terreno);
    }

    public boolean suUnidadPuedePosicionarseEn(Casilla siguienteCasilla) {
        return siguienteCasilla.suUnidadPuedePosicionarseEn(unidad);
    }

    public boolean suUnidadPuedePosicionarseEn(Unidad unidadRecibida) {
        return !ocupada() && unidadRecibida.puedePosicionarse(terreno);
    }

    // la unidad termina acá por movimiento o empuje así que se aplica el efecto del terreno
    public void recibirUnidadQueLlega(Unidad unidadQueLlega) {
        recibirUnidad(unidadQueLlega);
        this.terreno.aplicarEfecto(unidadQueLlega);
        retirarUnidadSiMurio();
    }

    public boolean suUnidadPuedeAtacar() {
        return terreno.permiteAtacar(unidad);
    }

    public void contaminarUnidad() {
        unidad.recibirContaminacion();
    }

    public boolean ocupada() {
        return unidad.ocupaCasilla();
    }

    public boolean suUnidadPuedeRecorrer(int movimientos) {
        return unidad.puedeRecorrer(movimientos);
    }

    public boolean suUnidadPuedeEntrarEn(Casilla destino) {
        return destino.puedeRecibirUnidad(unidad);
    }

    public void liberar() {
        unidad = new SinUnidad();
    }

    public void recibirAtaque(int danio) {
        unidad.recibirDanio(danio);
        retirarUnidadSiMurio();
        terreno.recibirAtaque(danio);
    }

    public void empujarUnidadHacia(Casilla destino) {
        unidad.serEmpujada(this, destino);
        retirarUnidadSiMurio();
        destino.retirarUnidadSiMurio();
    }

    private void retirarUnidadSiMurio() {
        unidad = unidad.sobreviviente();
    }

    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen) {
        unidad.chocarCon(empujada, origen, this);
    }

    public void dejarPasar(Unidad empujada, Casilla origen) {
        terreno.recibirUnidadEmpujada(empujada, origen, this);
    }

    public boolean detieneDisparos() {
        return unidad.ocupaCasilla() || terreno.bloqueaDisparos();
    }

    public void suUnidadAtaca(Posicion origen, Posicion objetivo, Tablero tablero) {
        unidad.atacar(origen, objetivo, tablero);
    }

    public boolean contiene(Unidad otra) {
        return unidad == otra;
    }

    public Comando moverUnidadA(Casilla destino) {
        return unidad.moverseEntre(this, destino);
    }

    public void reiniciarTurnoUnidad() {
        unidad.reiniciarTurno();
    }

    public void emergerUnidad(Vek vek) {
        if (ocupada()) {
            unidad.recibirDanioPorEmergencia();
            retirarUnidadSiMurio();
        } else {
            if (!terreno.esTransitablePorUnidadTerrestre()) {
              throw new AccionNoPermitidaException("Terreno invalido para emergencia");
            }
            recibirUnidadQueLlega(vek);
        }
    }

    public boolean tieneEdificioIntacto() {
        return terreno.esEdificioIntacto();
    }

    public void verificarUnidadControlablePorJugador() {
        unidad.verificarControlablePorJugador();
    }

    public void agregarPosicionSiContieneMech(Posicion posicion, List<Posicion> posiciones) {
        unidad.agregarPosicionDeMech(posicion, posiciones);
    }

    public String nombreTerreno() {
        return terreno.nombre();
    }

    public String nombreUnidad() {
        return unidad.nombre();
    }

    public int vidaUnidad() {
        return unidad.vida();
    }

    public boolean tieneUnidadContaminada() {
        return unidad.estaContaminada();
    }

    public boolean suUnidadPuedeMoverseEnTurno() {
        return unidad.puedeMoverseEnTurno();
    }

    public boolean suUnidadPuedeAtacarEnTurno() {
        return suUnidadPuedeAtacar() && unidad.puedeAtacarEnTurno();
    }

    public boolean suUnidadAlcanzaObjetivo(Tablero tablero, Posicion origen, Posicion objetivo) {
        return suUnidadPuedeAtacarEnTurno() && unidad.alcanzaObjetivo(tablero, origen, objetivo);
    }

    public boolean permiteEmergencia() {
        return terreno.esTransitablePorUnidadTerrestre();
    }
}