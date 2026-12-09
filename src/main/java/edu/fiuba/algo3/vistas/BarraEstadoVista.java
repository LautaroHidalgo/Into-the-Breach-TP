package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class BarraEstadoVista extends VBox {

    private static final int ENERGIA_MAXIMA = 5;

    private final Label turno = new Label();
    private final Label textoRed = new Label();
    private final HBox celdasEnergia = new HBox(4);
    private final Label fase = new Label();
    private final Label deshacer = new Label();
    private final Label mensaje = new Label();

    public BarraEstadoVista() {
        super(6);
        setPadding(new Insets(10, 16, 10, 16));
        setStyle("-fx-background-color: #171326; -fx-border-color: #49365F; -fx-border-width: 0 0 1.5 0;");

        String estiloPrincipal = "-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #f8fafc;";
        turno.setStyle(estiloPrincipal);
        textoRed.setStyle(estiloPrincipal);
        fase.setStyle(estiloPrincipal);
        deshacer.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #4ade80;");

        celdasEnergia.setAlignment(Pos.CENTER_LEFT);
        HBox bloqueRed = new HBox(8, textoRed, celdasEnergia);
        bloqueRed.setAlignment(Pos.CENTER_LEFT);

        mensaje.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #fde047;");
        mensaje.setWrapText(true);

        HBox datos = new HBox(28, turno, bloqueRed, fase, deshacer);
        datos.setAlignment(Pos.CENTER_LEFT);
        getChildren().addAll(datos, mensaje);
    }

    public void actualizar(Partida partida, String nombreDeFase) {
        int energia = partida.energiaDeLaRed();

        turno.setText("TURNO " + partida.numeroDeTurno() + "/" + partida.cantidadTotalDeTurnos());
        textoRed.setText("⚡ RED (" + energia + "/" + ENERGIA_MAXIMA + "):");
        dibujarCeldasDeRed(energia);
        fase.setText("FASE: " + nombreDeFase);

        boolean disp = partida.deshacerDisponible();
        deshacer.setText("↩ DESHACER: " + (disp ? "DISPONIBLE" : "USADO"));
        deshacer.setStyle(
                "-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: "
                        + (disp ? "#4ade80;" : "#B99AE8;")
        );
    }

    private void dibujarCeldasDeRed(int energiaActual) {
        celdasEnergia.getChildren().clear();
        Color colorEncendido = energiaActual <= 1 ? Color.web("#ef4444") : Color.web("#f59e0b");

        for (int i = 0; i < ENERGIA_MAXIMA; i++) {
            Rectangle celda = new Rectangle(18, 14);
            celda.setArcWidth(4);
            celda.setArcHeight(4);
            if (i < energiaActual) {
                celda.setFill(colorEncendido);
                celda.setStroke(Color.web("#fef3c7"));
                celda.setStrokeWidth(1.2);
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