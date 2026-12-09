
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ModoMoverHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class PanelAccionesVista extends VBox {

    private final Label titulo = new Label("UNIDAD SELECCIONADA");
    private final Label unidad = new Label("Ninguna");
    private final Label vida = new Label("-");
    private final Label contaminacion = new Label("-");

    private final Button botonModoMover = new Button("Modo Mover");

    public PanelAccionesVista(PantallaPartidaVista pantalla) {
        super(12);

        setPadding(new Insets(15));
        setMinWidth(190);

        setStyle(
                "-fx-background-color: #f0f2f5;"
                        + "-fx-border-color: #b0b7c3;"
                        + "-fx-border-width: 1;"
        );

        titulo.setStyle(
                "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #1e2a38;"
        );

        unidad.setStyle(
                "-fx-font-size: 16px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #1e2a38;"
        );

        vida.setStyle(
                "-fx-font-size: 14px;"
                        + "-fx-text-fill: #222222;"
        );

        contaminacion.setStyle(
                "-fx-font-size: 14px;"
                        + "-fx-text-fill: #222222;"
        );

        botonModoMover.setStyle("-fx-font-size: 14px;");
        botonModoMover.setOnAction(new ModoMoverHandler(pantalla));
        botonModoMover.setDisable(true);

        getChildren().addAll(
                titulo,
                unidad,
                vida,
                contaminacion,
                botonModoMover
        );
    }

    public void mostrarUnidad(Partida partida, Posicion posicion) {

        String nombre = partida.unidadEn(posicion);

        unidad.setText(nombreVisible(nombre));

        vida.setText(
                "Vida: " + partida.vidaUnidadEn(posicion) + " HP"
        );

        if (partida.estaContaminadaEn(posicion)) {
            contaminacion.setText("Estado: CONTAMINADO");
        } else {
            contaminacion.setText("Estado: Sin contaminación");
        }
    }

    public void actualizar(
            Partida partida,
            Posicion posicion,
            boolean faseJugador
    ) {
        if (posicion == null) {
            limpiar();
            return;
        }

        mostrarUnidad(partida, posicion);

        botonModoMover.setDisable(
                !faseJugador || !partida.unidadPuedeMoverseEn(posicion)
        );
    }

    public void limpiar() {
        unidad.setText("Ninguna");
        vida.setText("-");
        contaminacion.setText("-");
        botonModoMover.setDisable(true);
    }

    private String nombreVisible(String unidad) {
        switch (unidad) {
            case "MechCombate":
                return "Mech de Combate";
            case "MechCanon":
                return "Mech Cañón";
            case "MechArtilleria":
                return "Mech de Artillería";
            default:
                return unidad;
        }
    }
}
