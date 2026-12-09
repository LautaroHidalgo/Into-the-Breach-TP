package edu.fiuba.algo3.controllers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class SalirJuegoHandler implements EventHandler<ActionEvent> {

    @Override
    public void handle(ActionEvent evento) {
        Platform.exit();
    }
}