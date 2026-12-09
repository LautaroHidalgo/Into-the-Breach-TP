
package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.vistas.PantallaPartidaVista;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class SeleccionarCasillaHandler implements EventHandler<ActionEvent> {

    private final PantallaPartidaVista pantalla;
    private final Posicion posicion;

    public SeleccionarCasillaHandler(PantallaPartidaVista pantalla, Posicion posicion) {
        this.pantalla = pantalla;
        this.posicion = posicion;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            pantalla.seleccionarCasilla(posicion);
        } catch (RuntimeException e) {
            System.err.println("Error al seleccionar una casilla: " + e);
            pantalla.mostrarMensaje("No se pudo seleccionar esa unidad.");
        }
    }
}
