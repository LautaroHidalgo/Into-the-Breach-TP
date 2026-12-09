package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.PantallaPartidaVista;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ReiniciarMisionHandler implements EventHandler<ActionEvent> {

    private final PantallaPartidaVista pantalla;

    public ReiniciarMisionHandler(PantallaPartidaVista pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            pantalla.reiniciarMision();
        } catch (RuntimeException e) {
            System.err.println("Error al reiniciar la misión: " + e);
            pantalla.mostrarMensaje("No se pudo reiniciar la misión.");
        }
    }
}