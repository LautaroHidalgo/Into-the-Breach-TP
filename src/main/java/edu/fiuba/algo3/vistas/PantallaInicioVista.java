
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.IniciarMisionHandler;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PantallaInicioVista extends VBox {

    private final Button botonIniciar;
    private final Button botonSalir;
    private final Label mensaje;

    public PantallaInicioVista(App app) {
        super(20);

        setAlignment(Pos.CENTER);
        setPadding(new Insets(36));
        setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #100D1C, #21182F 55%, #392653);"
        );

        Label insignia = new Label("⚡");
        insignia.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-text-fill: #E9D5FF;" +
                        "-fx-background-color: #302044;" +
                        "-fx-background-radius: 50;" +
                        "-fx-border-color: #7546B8;" +
                        "-fx-border-radius: 50;" +
                        "-fx-padding: 12 16 12 16;"
        );

        Label etiqueta = new Label("PROTOCOLO DE DEFENSA");
        etiqueta.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #B99AE8;"
        );

        var rutaLogo = getClass().getResource("/imagenes/into-the-breach-logo.png");

        if (rutaLogo == null) {
            throw new IllegalStateException("No se encontró el logo del juego.");
        }

        Image imagenLogo = new Image(rutaLogo.toExternalForm());
        ImageView logo = new ImageView(imagenLogo);

        logo.setFitWidth(450);
        logo.setPreserveRatio(true);
        logo.setSmooth(true);

        Label subtitulo = new Label("Defendé la Red Eléctrica de los Veks");
        subtitulo.setStyle(
                "-fx-font-size: 17px;" +
                        "-fx-text-fill: #D8C9EA;"
        );
        subtitulo.setWrapText(true);

        Region linea = new Region();
        linea.setPrefSize(90, 3);
        linea.setMaxSize(90, 3);
        linea.setStyle(
                "-fx-background-color: #8052C7;" +
                        "-fx-background-radius: 3;"
        );


        botonIniciar = new Button("⚔   INICIAR MISIÓN");
        botonIniciar.setPrefSize(250, 52);
        botonIniciar.setStyle(estiloBoton(false));
        botonIniciar.setOnAction(new IniciarMisionHandler(app));

        botonIniciar.setOnMouseEntered(event ->
                botonIniciar.setStyle(estiloBoton(true))
        );

        botonIniciar.setOnMouseExited(event ->
                botonIniciar.setStyle(estiloBoton(false))
        );

        botonSalir = new Button("✕   SALIR DEL JUEGO");
        botonSalir.setPrefSize(250, 45);
        botonSalir.setStyle(estiloBotonSalir(false));
        botonSalir.setOnAction(event -> Platform.exit());

        botonSalir.setOnMouseEntered(event ->
                botonSalir.setStyle(estiloBotonSalir(true))
        );

        botonSalir.setOnMouseExited(event ->
                botonSalir.setStyle(estiloBotonSalir(false))
        );

        mensaje = new Label("");
        mensaje.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #FDA4AF;" +
                        "-fx-background-color: rgba(127, 29, 29, 0.25);" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 8 12 8 12;"
        );
        mensaje.setWrapText(true);
        mensaje.setMaxWidth(430);
        mensaje.setVisible(false);
        mensaje.setManaged(false);

        VBox tarjeta = new VBox(
                18,
                insignia,
                etiqueta,
                logo,
                subtitulo,
                linea,
                botonIniciar,
                botonSalir,
                mensaje
        );

        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPadding(new Insets(42, 46, 42, 46));
        tarjeta.setPrefWidth(560);
        tarjeta.setMaxWidth(560);
        tarjeta.setStyle(
                "-fx-background-color: rgba(23, 19, 38, 0.92);" +
                        "-fx-background-radius: 18;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-border-radius: 18;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.45), 28, 0.25, 0, 10);"
        );

        getChildren().add(tarjeta);
    }

    private String estiloBoton(boolean hover) {
        String color = hover ? "#9B68D5" : "#7546B8";

        return
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12 24 12 24;" +
                        "-fx-background-radius: 9;" +
                        "-fx-border-color: #B99AE8;" +
                        "-fx-border-radius: 9;" +
                        "-fx-cursor: hand;";
    }

    private String estiloBotonSalir(boolean hover) {
        return
                "-fx-background-color: " + (hover ? "#49365F" : "#21182F") + ";" +
                        "-fx-text-fill: #D8C9EA;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 24 10 24;" +
                        "-fx-background-radius: 9;" +
                        "-fx-border-color: #7546B8;" +
                        "-fx-border-radius: 9;" +
                        "-fx-cursor: hand;";
    }

    public void mostrarMensaje(String texto) {
        String contenido = texto == null ? "" : texto;
        mensaje.setText(contenido);

        boolean mostrar = !contenido.isBlank();
        mensaje.setVisible(mostrar);
        mensaje.setManaged(mostrar);
    }
}
