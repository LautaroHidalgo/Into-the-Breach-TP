
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class BotonCasillaVista extends Button {

    private static final int ANCHO = 84;
    private static final int ALTO = 68;

    private final Posicion posicion;
    private String estiloBase = "";
    private String estiloHover = "";

    public BotonCasillaVista(Posicion posicion) {
        this.posicion = posicion;
        setMinSize(ANCHO, ALTO);
        setPrefSize(ANCHO, ALTO);
        setMaxSize(ANCHO, ALTO);
        setPadding(Insets.EMPTY);

        setOnMouseEntered(e -> setStyle(estiloHover));
        setOnMouseExited(e -> setStyle(estiloBase));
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
        String borde = "-fx-border-color: #8b79a8; -fx-border-width: 1.2;";

        StackPane lienzo = new StackPane();
        lienzo.setPrefSize(ANCHO - 6, ALTO - 6);
        lienzo.getChildren().add(FabricaIconosVista.iconoTerreno(terreno));

        if (esEmergencia) {
            lienzo.getChildren().add(FabricaIconosVista.iconoEmergencia());
            Label etiquetaEmerge = crearEtiquetaEsquina("⬆ VEK", "#b45309");
            StackPane.setAlignment(etiquetaEmerge, Pos.BOTTOM_LEFT);
            lienzo.getChildren().add(etiquetaEmerge);
            fondo = "linear-gradient(to bottom, #fef9c3, #fde68a)";
        }

        if (partida.hayUnidadEn(posicion)) {
            String unidad = partida.unidadEn(posicion);
            int vida = partida.vidaUnidadEn(posicion);
            boolean contaminada = partida.estaContaminadaEn(posicion);
            lienzo.getChildren().add(FabricaIconosVista.iconoUnidadConVida(unidad, vida, contaminada));

            if (contaminada) {
                Label badgeAcido = crearEtiquetaEsquina("☣", "#7136A5");
                StackPane.setAlignment(badgeAcido, Pos.TOP_LEFT);
                lienzo.getChildren().add(badgeAcido);
            }
        }

        if (!ordenAtaquesVek.isEmpty()) {
            Label alertaAtaque = crearEtiquetaEsquina(
                    "!" + ordenAtaquesVek.replace(",", ", !"),
                    "#dc2626"
            );            StackPane.setAlignment(alertaAtaque, Pos.TOP_RIGHT);
            lienzo.getChildren().add(alertaAtaque);
            borde = "-fx-border-color: #ef4444; -fx-border-width: 2.8;";
        }

        if (destinoMovimiento) {
            fondo = "linear-gradient(to bottom, #dcfce7, #86efac)";
            borde = "-fx-border-color: #16a34a; -fx-border-width: 3;";
        }

        if (objetivoAtaque) {
            Circle mirilla = new Circle(19, Color.TRANSPARENT);
            mirilla.setStroke(Color.web("#ea580c"));
            mirilla.setStrokeWidth(2.5);
            mirilla.setMouseTransparent(true);
            lienzo.getChildren().add(mirilla);

            fondo = "linear-gradient(to bottom, #ffedd5, #fdba74)";
            borde = "-fx-border-color: #ea580c; -fx-border-width: 3.5;";
        }

        if (seleccionada) {
            borde = "-fx-border-color: #facc15; -fx-border-width: 4;";
            setEffect(new DropShadow(10, Color.web("#facc15")));
        } else {
            setEffect(null);
        }

        String comun =
                "-fx-background-radius: 5;" +
                        "-fx-border-radius: 5;" +
                        "-fx-cursor: hand;" +
                        "-fx-background-color: " + fondo + ";";

        estiloBase = comun + borde;
        estiloHover = selectedOrHighlightHover(seleccionada, comun, borde);

        setText("");
        setGraphic(lienzo);
        setStyle(isHover() ? estiloHover : estiloBase);
    }

    private String selectedOrHighlightHover(boolean seleccionada, String comun, String borde) {
        if (seleccionada) {
            return comun + borde;
        }
        return comun + "-fx-border-color: #B99AE8; -fx-border-width: 2.5;";
    }

    private Label crearEtiquetaEsquina(String texto, String colorFondo) {
        Label etiqueta = new Label(texto);
        etiqueta.setStyle(
                "-fx-background-color: " + colorFondo + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 0 5 0 5;" +
                        "-fx-background-radius: 4;"
        );
        etiqueta.setMouseTransparent(true);
        return etiqueta;
    }

    private String colorDeFondo(String terreno) {
        switch (terreno) {
            case "Agua":
                return "linear-gradient(to bottom, #e0f2fe, #7dd3fc)";
            case "Acido":
                return "linear-gradient(to bottom, #ecfccb, #bef264)";
            case "Montania":
                return "linear-gradient(to bottom, #f5f5f4, #d6d3d1)";
            case "Edificio":
                return "linear-gradient(to bottom, #e2d8ef, #c9bdd8)";
            case "EdificioDestruido":
                return "linear-gradient(to bottom, #c9bdd8, #a99bb9)";
            default:
                return "linear-gradient(to bottom, #f3eff8, #e2d8ef)";
        }
    }
}
