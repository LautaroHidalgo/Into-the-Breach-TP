package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.repositorios.CargadorPartidaJSON;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static final int ANCHO_VENTANA = 1020;
    private static final int ALTO_VENTANA = 740;
    private static final String RUTA_MISION = "src/main/mapas/misionInicial.json";

    private Stage stage;
    private PantallaInicioVista pantallaInicio;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.pantallaInicio = new PantallaInicioVista(this);

        Scene scene = new Scene(pantallaInicio, ANCHO_VENTANA, ALTO_VENTANA);
        stage.setTitle("Into the Breach - TP2 Algo3");
        stage.setMinWidth(990);
        stage.setMinHeight(720);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    public void iniciarMision() {
        Partida partida = new CargadorPartidaJSON().cargar(RUTA_MISION);
        stage.getScene().setRoot(new PantallaPartidaVista(partida));
    }

    public void mostrarErrorEnInicio(String texto) {
        if (pantallaInicio != null) {
            pantallaInicio.mostrarMensaje(texto);
        }
    }

    public static void main(String[] args) {
        launch();
    }
}