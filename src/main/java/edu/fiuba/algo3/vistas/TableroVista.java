
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.SeleccionarCasillaHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import java.util.List;
import javafx.scene.layout.GridPane;

public class TableroVista extends GridPane {

    private static final int LADO = 8;

    private final BotonCasillaVista[][] casillas =
            new BotonCasillaVista[LADO][LADO];

    public TableroVista(PantallaPartidaVista pantalla) {
        setHgap(2);
        setVgap(2);

        for (int fila = 0; fila < LADO; fila++) {
            for (int columna = 0; columna < LADO; columna++) {

                BotonCasillaVista casilla =
                        new BotonCasillaVista(new Posicion(fila, columna));

                casilla.setOnAction(
                        new SeleccionarCasillaHandler(
                                pantalla,
                                casilla.posicion()
                        )
                );

                casillas[fila][columna] = casilla;

                add(casilla, columna, fila);
            }
        }
    }

    public void actualizar(Partida partida) {
        actualizar(partida, List.of());
    }

    public void actualizar(
            Partida partida,
            List<Posicion> movimientosValidos
    ) {
        for (int fila = 0; fila < LADO; fila++) {
            for (int columna = 0; columna < LADO; columna++) {

                BotonCasillaVista casilla = casillas[fila][columna];

                boolean destinoMovimiento =
                        movimientosValidos.contains(casilla.posicion());

                casilla.actualizar(partida, destinoMovimiento);
            }
        }
    }
}
