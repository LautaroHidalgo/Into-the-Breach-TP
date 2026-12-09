package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.PantallaPartidaVista;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class AvanzarFaseHandler implements EventHandler<ActionEvent> {

    private final PantallaPartidaVista pantalla;

    public AvanzarFaseHandler(PantallaPartidaVista pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            pantalla.avanzarFase();
        } catch (RuntimeException e) {
            System.err.println("Error al avanzar de fase: " + e);
            pantalla.mostrarMensaje("No se pudo avanzar de fase en este momento.");
        }
    }
}