package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.repositorios.CargadorPartidaJSON;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private Stage stage;
    private PantallaInicioVista pantallaInicio;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.pantallaInicio = new PantallaInicioVista(this);

        stage.setTitle("Into the Breach");
        stage.setScene(new Scene(pantallaInicio, 800, 760));
        stage.show();
    }

    public void iniciarMision() {
        Partida partida = new CargadorPartidaJSON().cargar("src/main/mapas/misionInicial.json");
        stage.getScene().setRoot(new PantallaPartidaVista(partida));
    }

    public void mostrarErrorEnInicio(String texto) {
        pantallaInicio.mostrarMensaje(texto);
    }

    public static void main(String[] args) {
        launch();
    }
}