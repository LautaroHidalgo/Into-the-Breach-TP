package edu.fiuba.algo3.modelo.casilla;

import java.util.List;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.comandos.*;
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

    public boolean suUnidadPuedeRecorrer(int casillas) {
        return unidad.puedeRecorrer(casillas);
    }

    public boolean esTransitable() {
        return terreno.esTransitable();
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
            recibirUnidad(vek);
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

    public boolean esLibreYTransitable() {
        return esTransitable() && !ocupada();
    }

    public boolean permiteSobrevolar() {
        return terreno.permiteSobrevolar();
    }

    public boolean esSeguraPara(Desplazamiento desplazamiento) {
        return terreno.esSeguroPara(desplazamiento);
    }

    public boolean suUnidadPuedeAtravesar(Casilla destino) {
        return unidad.puedeAtravesar(destino);
    }

    public boolean suUnidadPuedeDetenerseEn(Casilla destino) {
        return unidad.puedeDetenerseEn(destino);
    }
}