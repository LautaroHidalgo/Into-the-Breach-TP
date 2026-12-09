package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.App;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class IniciarMisionHandler implements EventHandler<ActionEvent> {

    private final App app;

    public IniciarMisionHandler(App app) {
        this.app = app;
    }

    @Override
    public void handle(ActionEvent evento) {
        try {
            app.iniciarMision();
        } catch (RuntimeException e) {
            System.err.println("Error al iniciar la misión: " + e);
            app.mostrarErrorEnInicio("No se pudo iniciar la misión. Intentá de nuevo.");
        }
    }
}