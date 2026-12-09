
package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.PantallaPartidaVista;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ModoMoverHandler implements EventHandler<ActionEvent> {

    private final PantallaPartidaVista pantalla;

    public ModoMoverHandler(PantallaPartidaVista pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            pantalla.activarModoMover();
        } catch (RuntimeException e) {
            System.err.println("Error al activar modo mover: " + e);
            pantalla.mostrarMensaje(
                    "No se pudo activar el movimiento. Intentá nuevamente."
            );
        }
    }
}
