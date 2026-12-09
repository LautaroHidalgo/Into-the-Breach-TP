package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.PantallaPartidaVista;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ApuntarArmaHandler implements EventHandler<ActionEvent> {

    private final PantallaPartidaVista pantalla;
    private final boolean activarAtaque;

    public ApuntarArmaHandler(PantallaPartidaVista pantalla, boolean activarAtaque) {
        this.pantalla = pantalla;
        this.activarAtaque = activarAtaque;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            pantalla.cambiarModoAccion(activarAtaque);
        } catch (RuntimeException e) {
            System.err.println("Error al cambiar modo de acción: " + e);
            pantalla.mostrarMensaje("No se pudo cambiar de acción.");
        }
    }
}