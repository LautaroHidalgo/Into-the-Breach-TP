package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.IniciarMisionHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class PantallaInicioVista extends VBox {

    private final Button botonIniciar;
    private final Label mensaje;

    public PantallaInicioVista(App app) {
        super(20);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(40));
        setStyle("-fx-background-color: #1e2a38;");

        Label titulo = new Label("INTO THE BREACH");
        titulo.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitulo = new Label("Defendé la Red Eléctrica de los Veks");
        subtitulo.setStyle("-fx-font-size: 16px; -fx-text-fill: #d0d7de;");

        botonIniciar = new Button("Iniciar Misión");
        botonIniciar.setStyle("-fx-font-size: 18px; -fx-padding: 10 30 10 30;");
        botonIniciar.setOnAction(new IniciarMisionHandler(app));

        mensaje = new Label("");
        mensaje.setStyle("-fx-font-size: 14px; -fx-text-fill: #ffb4b4;");
        mensaje.setWrapText(true);

        getChildren().addAll(titulo, subtitulo, botonIniciar, mensaje);
    }

    public void mostrarMensaje(String texto) {
        mensaje.setText(texto);
    }
}