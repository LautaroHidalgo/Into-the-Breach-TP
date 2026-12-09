package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.PantallaPartidaVista;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class DeshacerMovimientoHandler implements EventHandler<ActionEvent> {

    private final PantallaPartidaVista pantalla;

    public DeshacerMovimientoHandler(PantallaPartidaVista pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            pantalla.deshacerMovimiento();
        } catch (RuntimeException e) {
            System.err.println("Error al deshacer movimiento: " + e);
            String motivo = (e.getMessage() != null && !e.getMessage().isBlank())
                    ? e.getMessage()
                    : "No se puede deshacer el movimiento en este momento.";
            pantalla.mostrarMensaje(motivo);
        }
    }
}