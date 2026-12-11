
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class BarraEstadoVista extends VBox {

    private static final int ENERGIA_MAXIMA = 5;

    private final Label turno = new Label();
    private final Label textoRed = new Label();
    private final HBox celdasEnergia = new HBox(5);
    private final Label fase = new Label();
    private final Label deshacer = new Label();
    private final Label mensaje = new Label();

    public BarraEstadoVista() {
        super(7);
        setPadding(new Insets(10, 16, 10, 16));
        setStyle(
                "-fx-background-color: linear-gradient(to bottom, #171326, #100D1C);" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-width: 0 0 1.5 0;"
        );

        String estiloCapsula =
                "-fx-background-color: #21182F;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 4 12 4 12;" +
                        "-fx-font-size: 16.5px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #f8fafc;";

        turno.setStyle(estiloCapsula);
        fase.setStyle(estiloCapsula);

        textoRed.setStyle("-fx-font-size: 16.5px; -fx-font-weight: bold; -fx-text-fill: #f8fafc;");
        celdasEnergia.setAlignment(Pos.CENTER_LEFT);
        HBox bloqueRed = new HBox(8, textoRed, celdasEnergia);
        bloqueRed.setAlignment(Pos.CENTER_LEFT);
        bloqueRed.setStyle(
                "-fx-background-color: #21182F;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 4 12 4 12;"
        );

        mensaje.setStyle(
                "-fx-background-color: #100D1C;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-radius: 5;" +
                        "-fx-padding: 5 12 5 12;" +
                        "-fx-font-size: 15.5px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #fde047;"
        );
        mensaje.setMaxWidth(Double.MAX_VALUE);
        mensaje.setWrapText(true);

        HBox datos = new HBox(14, turno, bloqueRed, fase, deshacer);
        datos.setAlignment(Pos.CENTER_LEFT);
        getChildren().addAll(datos, mensaje);
    }

    public void actualizar(Partida partida, String nombreDeFase) {
        int energia = partida.energiaDeLaRed();

        turno.setText("⏱ TURNO " + partida.numeroDeTurno() + " / " + partida.cantidadTotalDeTurnos());
        textoRed.setText("⚡ RED (" + energia + "/" + ENERGIA_MAXIMA + ")");
        dibujarCeldasDeRed(energia);
        fase.setText("🎮 " + nombreDeFase);

        boolean disp = partida.deshacerDisponible();
        deshacer.setText("↩ DESHACER: " + (disp ? "DISPONIBLE" : "USADO"));
        deshacer.setStyle(
                "-fx-background-color: #21182F;" +
                        "-fx-border-color: " + (disp ? "#22c55e;" : "#49365F;") +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 4 12 4 12;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: " + (disp ? "#4ade80;" : "#B99AE8;")
        );
    }

    private void dibujarCeldasDeRed(int energiaActual) {
        celdasEnergia.getChildren().clear();
        boolean critico = energiaActual <= 1;
        Color colorEncendido = critico ? Color.web("#ef4444") : Color.web("#f59e0b");
        DropShadow brillo = new DropShadow(7, critico ? Color.web("#ef4444") : Color.web("#fbbf24"));

        for (int i = 0; i < ENERGIA_MAXIMA; i++) {
            Rectangle celda = new Rectangle(21, 15);
            celda.setArcWidth(5);
            celda.setArcHeight(5);
            if (i < energiaActual) {
                celda.setFill(colorEncendido);
                celda.setStroke(Color.web("#fef3c7"));
                celda.setStrokeWidth(1.3);
                celda.setEffect(brillo);
            } else {
                celda.setFill(Color.web("#21182F"));
                celda.setStroke(Color.web("#49365F"));
                celda.setStrokeWidth(1.0);
            }
            celdasEnergia.getChildren().add(celda);
        }
    }

    public void mostrarMensaje(String texto) {
        mensaje.setText(texto);
    }
}
