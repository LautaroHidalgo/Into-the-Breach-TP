
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.SeleccionarCasillaHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import java.util.List;
import java.util.Set;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class TableroVista extends GridPane {

    private static final int LADO = 8;

    private final BotonCasillaVista[][] casillas = new BotonCasillaVista[LADO][LADO];

    public TableroVista(PantallaPartidaVista pantalla) {
        setHgap(3);
        setVgap(3);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(8));
        setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        setStyle(
                "-fx-background-color: #21182F;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-width: 2;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;"
        );
        setEffect(new DropShadow(16, Color.rgb(0, 0, 0, 0.55)));

        for (int fila = 0; fila < LADO; fila++) {
            for (int columna = 0; columna < LADO; columna++) {
                BotonCasillaVista casilla = new BotonCasillaVista(new Posicion(fila, columna));
                casilla.setOnAction(new SeleccionarCasillaHandler(pantalla, casilla.posicion()));
                casillas[fila][columna] = casilla;
                add(casilla, columna, fila);
            }
        }
    }

    public void actualizar(
            Partida partida,
            Posicion seleccionada,
            List<Posicion> movimientosValidos,
            List<Posicion> objetivosValidos
    ) {
        List<Posicion> ataquesVek = partida.posicionesAtaquesAnunciados();
        Set<Posicion> emergencias = partida.posicionesEmergenciasAnunciadas();

        for (int fila = 0; fila < LADO; fila++) {
            for (int columna = 0; columna < LADO; columna++) {
                BotonCasillaVista casilla = casillas[fila][columna];
                Posicion pos = casilla.posicion();

                casilla.actualizar(
                        partida,
                        pos.equals(seleccionada),
                        movimientosValidos.contains(pos),
                        objetivosValidos.contains(pos),
                        formatearOrdenDeAtaques(pos, ataquesVek),
                        emergencias.contains(pos)
                );
            }
        }
    }

    public static String formatearOrdenDeAtaques(Posicion pos, List<Posicion> ataquesVek) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ataquesVek.size(); i++) {
            if (ataquesVek.get(i).equals(pos)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(i + 1).append("°");
            }
        }
        return sb.toString();
    }
}
