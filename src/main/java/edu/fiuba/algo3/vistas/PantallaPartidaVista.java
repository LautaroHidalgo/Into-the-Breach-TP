
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.AvanzarFaseHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.partida.ResultadoPartida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class PantallaPartidaVista extends BorderPane {

    private static final String[] FASES = {
            "Fase de los Vek",
            "Fase del Jugador",
            "Resolución",
            "Emergencia"
    };

    private final Partida partida;
    private final TableroVista tablero;
    private final BarraEstadoVista barra;
    private final PanelAccionesVista panelAcciones;
    private final Button botonAvanzar;

    private int indiceFase = 0;

    private Posicion posicionSeleccionada;

    private boolean modoMover = false;

    private List<Posicion> movimientosDisponibles = List.of();

    public PantallaPartidaVista(Partida partida) {
        this.partida = partida;
        this.tablero = new TableroVista(this);
        this.barra = new BarraEstadoVista();
        this.panelAcciones = new PanelAccionesVista(this);

        botonAvanzar = new Button("Avanzar Fase");
        botonAvanzar.setStyle("-fx-font-size: 14px;");
        botonAvanzar.setOnAction(new AvanzarFaseHandler(this));

        HBox abajo = new HBox(10, botonAvanzar);
        abajo.setAlignment(Pos.CENTER);
        abajo.setPadding(new Insets(10));

        setTop(barra);
        setCenter(tablero);
        setRight(panelAcciones);
        setBottom(abajo);

        setPadding(new Insets(0));

        BorderPane.setAlignment(tablero, Pos.CENTER);
        BorderPane.setMargin(tablero, new Insets(10));
        BorderPane.setMargin(panelAcciones, new Insets(10));

        refrescar();
    }

    public void seleccionarCasilla(Posicion posicion) {

        if (modoMover) {

            if (movimientosDisponibles.contains(posicion)) {
                ejecutarMovimiento(posicion);
                return;
            }

            if (partida.hayUnidadEn(posicion)
                    && partida.unidadEn(posicion).startsWith("Mech")) {

                modoMover = false;
                movimientosDisponibles = List.of();

                seleccionarMech(posicion);
                return;
            }

            barra.mostrarMensaje(
                    "Elegí una casilla marcada como MOVER."
            );
            return;
        }

        if (!partida.hayUnidadEn(posicion)) {
            limpiarSeleccion();

            barra.mostrarMensaje(
                    "Esa casilla está vacía. Seleccioná uno de tus Mechs."
            );
            return;
        }

        String unidad = partida.unidadEn(posicion);

        if (!unidad.startsWith("Mech")) {
            limpiarSeleccion();

            barra.mostrarMensaje(
                    "Esa unidad es un Vek. Seleccioná uno de tus Mechs."
            );
            return;
        }

        seleccionarMech(posicion);
    }

    private void seleccionarMech(Posicion posicion) {

        posicionSeleccionada = posicion;

        panelAcciones.actualizar(
                partida,
                posicionSeleccionada,
                indiceFase == 1
        );

        tablero.actualizar(partida, movimientosDisponibles);

        barra.mostrarMensaje("Mech seleccionado.");
    }

    public void activarModoMover() {

        if (partida.resultado() != ResultadoPartida.EN_CURSO) {
            barra.mostrarMensaje("La partida ya terminó.");
            return;
        }

        if (indiceFase != 1) {
            barra.mostrarMensaje(
                    "Solo podés mover unidades durante la Fase del Jugador."
            );
            return;
        }

        if (posicionSeleccionada == null) {
            barra.mostrarMensaje("Primero seleccioná un Mech.");
            return;
        }

        if (!partida.unidadPuedeMoverseEn(posicionSeleccionada)) {
            barra.mostrarMensaje(
                    "Este Mech no puede moverse en este momento."
            );
            return;
        }

        List<Posicion> validos =
                partida.movimientosValidosDesde(posicionSeleccionada);

        if (validos.isEmpty()) {
            barra.mostrarMensaje(
                    "Este Mech no tiene movimientos disponibles."
            );
            return;
        }

        movimientosDisponibles = validos;
        modoMover = true;

        tablero.actualizar(partida, movimientosDisponibles);

        barra.mostrarMensaje(
                "Elegí una casilla marcada como MOVER."
        );
    }

    private void ejecutarMovimiento(Posicion destino) {

        try {
            partida.moverUnidad(posicionSeleccionada, destino);

            modoMover = false;
            movimientosDisponibles = List.of();
            posicionSeleccionada = null;

            panelAcciones.limpiar();

            barra.mostrarMensaje("¡Movimiento realizado!");

            refrescar();

        } catch (RuntimeException e) {

            System.err.println("Error al mover la unidad: " + e);

            modoMover = false;
            movimientosDisponibles = List.of();

            tablero.actualizar(partida, movimientosDisponibles);

            barra.mostrarMensaje(
                    "No se pudo realizar el movimiento. Intentá nuevamente."
            );
        }
    }

    private void limpiarSeleccion() {

        posicionSeleccionada = null;
        modoMover = false;
        movimientosDisponibles = List.of();

        panelAcciones.limpiar();

        tablero.actualizar(partida, movimientosDisponibles);
    }

    public Posicion posicionSeleccionada() {
        return posicionSeleccionada;
    }

    public void avanzarFase() {

        partida.avanzarFase();

        indiceFase = (indiceFase + 1) % FASES.length;

        limpiarSeleccion();

        barra.mostrarMensaje("");

        refrescar();
    }

    public void mostrarMensaje(String texto) {
        barra.mostrarMensaje(texto);
    }

    private void refrescar() {

        ResultadoPartida resultado = partida.resultado();

        String nombreDeFase = FASES[indiceFase];

        if (resultado != ResultadoPartida.EN_CURSO) {

            nombreDeFase = "Partida terminada";

            botonAvanzar.setDisable(true);

            limpiarSeleccion();

            barra.mostrarMensaje(
                    resultado == ResultadoPartida.VICTORIA
                            ? "¡VICTORIA!"
                            : "DERROTA"
            );
        }

        tablero.actualizar(partida, movimientosDisponibles);

        panelAcciones.actualizar(
                partida,
                posicionSeleccionada,
                indiceFase == 1 && resultado == ResultadoPartida.EN_CURSO
        );

        barra.actualizar(partida, nombreDeFase);
    }
}
