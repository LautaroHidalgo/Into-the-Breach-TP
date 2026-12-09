package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class BotonCasillaVista extends Button {

    private static final int ANCHO = 82;
    private static final int ALTO = 68;

    private final Posicion posicion;

    public BotonCasillaVista(Posicion posicion) {
        this.posicion = posicion;
        setMinSize(ANCHO, ALTO);
        setPrefSize(ANCHO, ALTO);
        setMaxSize(ANCHO, ALTO);
        setPadding(Insets.EMPTY);
    }

    public Posicion posicion() {
        return posicion;
    }

    public void actualizar(
            Partida partida,
            boolean seleccionada,
            boolean destinoMovimiento,
            boolean objetivoAtaque,
            String ordenAtaquesVek,
            boolean esEmergencia
    ) {
        String terreno = partida.terrenoEn(posicion);
        String fondo = colorDeFondo(terreno);
        String borde = "-fx-border-color: #94a3b8; -fx-border-width: 1;";

        StackPane lienzo = new StackPane();
        lienzo.setPrefSize(ANCHO - 6, ALTO - 6);
        lienzo.getChildren().add(FabricaIconosVista.iconoTerreno(terreno));

        if (esEmergencia) {
            lienzo.getChildren().add(FabricaIconosVista.iconoEmergencia());
            Label etiquetaEmerge = crearEtiquetaEsquina("⬆ VEK", "#b45309");
            StackPane.setAlignment(etiquetaEmerge, Pos.BOTTOM_LEFT);
            lienzo.getChildren().add(etiquetaEmerge);
            fondo = "#fef3c7";
        }

        if (partida.hayUnidadEn(posicion)) {
            String unidad = partida.unidadEn(posicion);
            int vida = partida.vidaUnidadEn(posicion);
            boolean contaminada = partida.estaContaminadaEn(posicion);
            lienzo.getChildren().add(FabricaIconosVista.iconoUnidadConVida(unidad, vida, contaminada));

            if (contaminada) {
                Label badgeAcido = crearEtiquetaEsquina("☣", "#7e22ce");
                StackPane.setAlignment(badgeAcido, Pos.TOP_LEFT);
                lienzo.getChildren().add(badgeAcido);
            }
        }

        if (!ordenAtaquesVek.isEmpty()) {
            Label alertaAtaque = crearEtiquetaEsquina("!" + ordenAtaquesVek, "#dc2626");
            StackPane.setAlignment(alertaAtaque, Pos.TOP_RIGHT);
            lienzo.getChildren().add(alertaAtaque);
            borde = "-fx-border-color: #ef4444; -fx-border-width: 2.5;";
        }

        if (destinoMovimiento) {
            fondo = "#bbf7d0";
            borde = "-fx-border-color: #16a34a; -fx-border-width: 3;";
        }

        if (objetivoAtaque) {
            Circle mirilla = new Circle(19, Color.TRANSPARENT);
            mirilla.setStroke(Color.web("#ea580c"));
            mirilla.setStrokeWidth(2.4);
            mirilla.setMouseTransparent(true);
            lienzo.getChildren().add(mirilla);

            fondo = "#fed7aa";
            borde = "-fx-border-color: #ea580c; -fx-border-width: 3.5;";
        }

        if (seleccionada) {
            borde = "-fx-border-color: #facc15; -fx-border-width: 4;";
        }

        setText("");
        setGraphic(lienzo);
        setStyle(
                "-fx-background-radius: 0;"
                        + "-fx-background-color: " + fondo + ";"
                        + borde
        );
    }

    private Label crearEtiquetaEsquina(String texto, String colorFondo) {
        Label etiqueta = new Label(texto);
        etiqueta.setStyle(
                "-fx-background-color: " + colorFondo + ";"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 0 4 0 4;"
                        + "-fx-background-radius: 3;"
        );
        etiqueta.setMouseTransparent(true);
        return etiqueta;
    }

    private String colorDeFondo(String terreno) {
        switch (terreno) {
            case "Agua":
                return "#bae6fd";
            case "Acido":
                return "#d9f99d";
            case "Montania":
                return "#e7e5e4";
            case "Edificio":
                return "#e2e8f0";
            case "EdificioDestruido":
                return "#cbd5e1";
            default:
                return "#f1f5f9";
        }
    }
}