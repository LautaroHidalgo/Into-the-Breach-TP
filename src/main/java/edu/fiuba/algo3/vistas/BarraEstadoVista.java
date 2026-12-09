package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BarraEstadoVista extends VBox {

    private final Label turno = new Label();
    private final Label redElectrica = new Label();
    private final Label fase = new Label();
    private final Label mensaje = new Label();

    public BarraEstadoVista() {
        super(6);
        setPadding(new Insets(10));
        setStyle("-fx-background-color: #1e2a38;");

        String estilo = "-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;";
        turno.setStyle(estilo);
        redElectrica.setStyle(estilo);
        fase.setStyle(estilo);

        mensaje.setStyle("-fx-font-size: 14px; -fx-text-fill: #ffd479;");
        mensaje.setWrapText(true);

        HBox datos = new HBox(30, turno, redElectrica, fase);
        getChildren().addAll(datos, mensaje);
    }

    public void actualizar(Partida partida, String nombreDeFase) {
        turno.setText("Turno " + partida.numeroDeTurno() + "/" + partida.cantidadTotalDeTurnos());
        redElectrica.setText("Red Eléctrica: " + partida.energiaDeLaRed());
        fase.setText("Fase: " + nombreDeFase);
    }

    public void mostrarMensaje(String texto) {
        mensaje.setText(texto);
    }
}