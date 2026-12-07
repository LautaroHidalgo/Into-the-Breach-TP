package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.comandos.*;
import edu.fiuba.algo3.modelo.unidades.SinUnidad;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Desplazamiento;

public class Casilla {
    private Terreno terreno;
    private Unidad unidad = new SinUnidad();
    private Posicion posicion;

    public Casilla(Terreno terreno){
        this.terreno = terreno;
    }

    public void ubicarseEn(Posicion posicion) {
        this.posicion = posicion;
    }

    public boolean esIgual(Casilla otraCasilla){
        return otraCasilla.compararme(terreno);
    } 

    private boolean compararme(Terreno otroTerreno){
        return terreno.esIgual(otroTerreno);
    }

    public void recibirUnidad(Unidad unidadRecibida){
        this.unidad = unidadRecibida;
        unidadRecibida.ubicarseEn(this.posicion);
    }

    //ubica la unidad SIN aplicar el efecto del terreno
    public boolean puedeRecibirUnidad(Unidad unidadRecibida){
        return esTransitable() && !ocupada();
    }

    // la unidad termina acá por movimiento o empuje así que se aplica el efecto del terreno
    public void recibirUnidadQueLlega(Unidad unidadQueLlega) {
        recibirUnidad(unidadQueLlega);
        this.terreno.aplicarEfecto(unidadQueLlega);
        retirarUnidadSiMurio();
    }

    // el terreno decide si su unidad puede atacar desde acá (en el Agua la terrestre no)
    public boolean suUnidadPuedeAtacar() {
        return terreno.permiteAtacar(unidad);
    }

    //contamina a la unidad que ocupa la casilla (si está vacía SinUnidad no hace nada)
    public void contaminarUnidad() {
        unidad.recibirContaminacion();
    }

    public boolean ocupada(){
        return unidad.ocupaCasilla();
    }

    public boolean suUnidadPuedeRecorrer(int casillas) {
        return unidad.puedeRecorrer(casillas);
    }

    public boolean suUnidadPuedeEntrarEn(Casilla destino) {
        return destino.puedeRecibirUnidad(unidad);
    }

    public boolean esTransitable() {
        return terreno.esTransitable();
    }

    public void liberar() {
        unidad = new SinUnidad();
    }

    //el ataque le llega a lo que haya en la casilla, Si está vacía SinUnidad no hace nada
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

    // una unidad si muere se retira del tablero en el momento que muere
    private void retirarUnidadSiMurio() {
        unidad = unidad.sobreviviente();
    }

    //la unidad que ocupa esta casilla decide si hay choque, si está vacía decide el terreno
    public void recibirUnidadEmpujada(Unidad empujada, Casilla origen) {
        unidad.chocarCon(empujada, origen, this);
    }

    //la casilla está vacía así que el terreno decide si la unidad entra o choca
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
        }else{
            recibirUnidad(vek);
        }
    }

    public boolean tieneEdificioIntacto() {
        return terreno.esEdificioIntacto();
    }

    public boolean tieneMech() {
        return unidad.esMech();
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
