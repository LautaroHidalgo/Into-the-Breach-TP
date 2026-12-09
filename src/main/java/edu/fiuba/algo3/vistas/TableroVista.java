package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.SeleccionarCasillaHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javafx.scene.layout.GridPane;

public class TableroVista extends GridPane {

    private static final int LADO = 8;

    private final BotonCasillaVista[][] casillas = new BotonCasillaVista[LADO][LADO];

    public TableroVista(PantallaPartidaVista pantalla) {
        setHgap(2);
        setVgap(2);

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
        List<Posicion> ataquesAnunciados = partida.posicionesAtaquesAnunciados();
        Set<Posicion> emergencias = partida.posicionesEmergenciasAnunciadas();

        for (int fila = 0; fila < LADO; fila++) {
            for (int columna = 0; columna < LADO; columna++) {
                BotonCasillaVista casilla = casillas[fila][columna];
                Posicion pos = casilla.posicion();

                boolean esSeleccionada = pos.equals(seleccionada);
                boolean destinoMovimiento = movimientosValidos.contains(pos);
                boolean objetivoAtaque = objetivosValidos.contains(pos);
                String ordenAtaques = formatearOrdenDeAtaques(pos, ataquesAnunciados);
                boolean esEmergencia = emergencias.contains(pos);

                casilla.actualizar(
                        partida,
                        esSeleccionada,
                        destinoMovimiento,
                        objetivoAtaque,
                        ordenAtaques,
                        esEmergencia
                );
            }
        }
    }

    public static String formatearOrdenDeAtaques(Posicion casilla, List<Posicion> ataquesAnunciados) {
        List<String> indices = new ArrayList<>();
        for (int i = 0; i < ataquesAnunciados.size(); i++) {
            if (ataquesAnunciados.get(i).equals(casilla)) {
                indices.add((i + 1) + "°");
            }
        }
        return String.join(", ", indices);
    }
}