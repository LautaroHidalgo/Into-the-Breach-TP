package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.AvanzarFaseHandler;
import edu.fiuba.algo3.controllers.ReiniciarMisionHandler;
import edu.fiuba.algo3.controllers.SalirJuegoHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.partida.ResultadoPartida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.repositorios.CargadorPartidaJSON;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class PantallaPartidaVista extends BorderPane {

    private static final String RUTA_MISION = "src/main/mapas/misionInicial.json";

    private Partida partida;
    private final TableroVista tablero;
    private final BarraEstadoVista barra;
    private final PanelAccionesVista panelAcciones;
    private final Button botonTerminarTurno;

    private final VBox cartelFinDePartida = new VBox(12);
    private final Label tituloResultado = new Label();
    private final Label resumenResultado = new Label();

    private final Set<Posicion> mechsMovidosSinAtacar = new HashSet<>();
    private Posicion mechSeleccionado;
    private Posicion casillaInspeccionada;
    private Posicion ultimoMechMovido;
    private boolean apuntandoArma = false;
    private List<Posicion> movimientosDisponibles = List.of();
    private List<Posicion> objetivosDisponibles = List.of();

    public PantallaPartidaVista(Partida partida) {
        this.partida = partida;
        this.tablero = new TableroVista(this);
        this.barra = new BarraEstadoVista();
        this.panelAcciones = new PanelAccionesVista(this);

        setStyle("-fx-background-color: #171323;");

        botonTerminarTurno = new Button("⏭  TERMINAR TURNO");
        botonTerminarTurno.setStyle(
                "-fx-background-color: #7965B5;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 15px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 8 20 8 20;"
                        + "-fx-background-radius: 6;"
                        + "-fx-cursor: hand;"
        );
        botonTerminarTurno.setOnAction(new AvanzarFaseHandler(this));

        Button botonReiniciar = new Button("↻  NUEVA MISIÓN");
        botonReiniciar.setStyle(
                "-fx-background-color: #383047;"
                        + "-fx-text-fill: #f8fafc;"
                        + "-fx-font-size: 13.5px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 8 14 8 14;"
                        + "-fx-background-radius: 6;"
                        + "-fx-cursor: hand;"
        );
        botonReiniciar.setOnAction(new ReiniciarMisionHandler(this));

        Button botonSalir = new Button("✖  SALIR");
        botonSalir.setStyle(
                "-fx-background-color: #7f1d1d;"
                        + "-fx-text-fill: #fecaca;"
                        + "-fx-font-size: 13.5px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 8 14 8 14;"
                        + "-fx-background-radius: 6;"
                        + "-fx-cursor: hand;"
        );
        botonSalir.setOnAction(new SalirJuegoHandler());

        configurarCartelFinDePartida();

        StackPane centroConOverlay = new StackPane(tablero, cartelFinDePartida);
        StackPane.setAlignment(tablero, Pos.CENTER);
        StackPane.setAlignment(cartelFinDePartida, Pos.CENTER);

        HBox abajo = new HBox(12, botonTerminarTurno, botonReiniciar, botonSalir);
        abajo.setAlignment(Pos.CENTER);
        abajo.setPadding(new Insets(8));
        abajo.setStyle(
                "-fx-background-color: #211B2D;"
                        + "-fx-border-color: #453858;"
                        + "-fx-border-width: 1 0 0 0;"
        );
        setTop(barra);
        setCenter(centroConOverlay);
        setRight(panelAcciones);
        setBottom(abajo);

        BorderPane.setMargin(centroConOverlay, new Insets(8));
        BorderPane.setMargin(panelAcciones, new Insets(8, 10, 8, 2));

        this.partida.avanzarFase();
        barra.mostrarMensaje("Turno 1: seleccioná un Mech azul para mover o atacar.");
        refrescar();
    }

    private void configurarCartelFinDePartida() {
        cartelFinDePartida.setAlignment(Pos.CENTER);
        cartelFinDePartida.setPadding(new Insets(24, 34, 24, 34));
        cartelFinDePartida.setMaxSize(380, 230);

        tituloResultado.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");
        resumenResultado.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #e2e8f0;");
        resumenResultado.setAlignment(Pos.CENTER);

        Button botonJugarDeNuevo = new Button("↻  JUGAR DE NUEVO");
        botonJugarDeNuevo.setStyle(
                "-fx-background-color: #2563eb;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 9 22 9 22;"
                        + "-fx-background-radius: 6;"
                        + "-fx-cursor: hand;"
        );
        botonJugarDeNuevo.setOnAction(new ReiniciarMisionHandler(this));

        cartelFinDePartida.getChildren().addAll(tituloResultado, resumenResultado, botonJugarDeNuevo);
        cartelFinDePartida.setVisible(false);
    }

    public void seleccionarCasilla(Posicion posicion) {
        if (!esFaseDelJugador()) {
            casillaInspeccionada = posicion;
            refrescar();
            return;
        }

        if (hayMechEn(posicion) && !posicion.equals(mechSeleccionado)) {
            seleccionarMech(posicion);
            return;
        }

        if (mechSeleccionado != null) {
            if (apuntandoArma && objetivosDisponibles.contains(posicion)) {
                ejecutarAtaque(posicion);
                return;
            }
            if (!apuntandoArma && movimientosDisponibles.contains(posicion)) {
                ejecutarMovimiento(posicion);
                return;
            }
            if (posicion.equals(mechSeleccionado)) {
                limpiarSeleccion();
                barra.mostrarMensaje("Selección cancelada.");
                refrescar();
                return;
            }
        }

        limpiarSeleccion();
        casillaInspeccionada = posicion;
        barra.mostrarMensaje("Casilla inspeccionada: tocá un Mech azul para actuar.");
        refrescar();
    }

    private void seleccionarMech(Posicion posicion) {
        mechSeleccionado = posicion;
        casillaInspeccionada = posicion;

        if (partida.unidadPuedeMoverseEn(posicion)) {
            activarVistaMovimiento();
        } else if (partida.unidadPuedeAtacarEn(posicion)) {
            activarVistaAtaque();
        } else {
            apuntandoArma = false;
            movimientosDisponibles = List.of();
            objetivosDisponibles = List.of();
            if (mechsMovidosSinAtacar.contains(posicion)) {
                barra.mostrarMensaje("En el agua el Mech no puede atacar (podés deshacer el movimiento).");
            } else {
                barra.mostrarMensaje("Este Mech ya completó sus acciones en este turno.");
            }
            refrescar();
        }
    }

    private void activarVistaMovimiento() {
        apuntandoArma = false;
        movimientosDisponibles = partida.movimientosValidosDesde(mechSeleccionado);
        objetivosDisponibles = List.of();
        barra.mostrarMensaje("Mover: tocá una casilla verde (o '🎯 ATACAR' a la derecha para disparar sin moverte).");
        refrescar();
    }

    private void activarVistaAtaque() {
        apuntandoArma = true;
        movimientosDisponibles = List.of();
        objetivosDisponibles = partida.objetivosValidosDesde(mechSeleccionado);
        if (objetivosDisponibles.isEmpty()) {
            barra.mostrarMensaje("No hay objetivos válidos al alcance desde esta casilla.");
        } else {
            barra.mostrarMensaje("Atacar: tocá una casilla naranja con mirilla para disparar.");
        }
        refrescar();
    }

    public void cambiarModoAccion(boolean activarAtaque) {
        if (!esFaseDelJugador() || mechSeleccionado == null) {
            return;
        }
        if (activarAtaque && partida.unidadPuedeAtacarEn(mechSeleccionado)) {
            activarVistaAtaque();
        } else if (!activarAtaque && partida.unidadPuedeMoverseEn(mechSeleccionado)) {
            activarVistaMovimiento();
        }
    }

    public void deshacerMovimiento() {
        Posicion objetivoDeshacer = posicionCandidataADeshacer();
        if (objetivoDeshacer == null) {
            barra.mostrarMensaje("No hay ningún movimiento disponible para deshacer.");
            return;
        }
        partida.deshacerMovimiento(objetivoDeshacer);
        mechsMovidosSinAtacar.clear();
        ultimoMechMovido = null;
        limpiarSeleccion();
        barra.mostrarMensaje("↩ Movimiento deshecho (ya usaste el deshacer de este turno).");
        refrescar();
    }

    private Posicion posicionCandidataADeshacer() {
        if (!esFaseDelJugador() || !partida.deshacerDisponible()) {
            return null;
        }
        if (mechSeleccionado != null) {
            return mechsMovidosSinAtacar.contains(mechSeleccionado) ? mechSeleccionado : null;
        }
        if (ultimoMechMovido != null && mechsMovidosSinAtacar.contains(ultimoMechMovido)) {
            return ultimoMechMovido;
        }
        return null;
    }

    public void reiniciarMision() {
        this.partida = new CargadorPartidaJSON().cargar(RUTA_MISION);
        this.partida.avanzarFase();
        this.mechsMovidosSinAtacar.clear();
        this.ultimoMechMovido = null;
        this.botonTerminarTurno.setDisable(false);
        this.cartelFinDePartida.setVisible(false);
        limpiarSeleccion();
        barra.mostrarMensaje("Nueva misión iniciada: ¡es tu turno!");
        refrescar();
    }

    private void ejecutarMovimiento(Posicion destino) {
        try {
            partida.moverUnidad(mechSeleccionado, destino);
            mechsMovidosSinAtacar.add(destino);
            ultimoMechMovido = destino;
            seleccionarMech(destino);
        } catch (RuntimeException e) {
            System.err.println("Error al mover la unidad: " + e);
            limpiarSeleccion();
            barra.mostrarMensaje("Movimiento no permitido.");
            refrescar();
        }
    }

    private void ejecutarAtaque(Posicion objetivo) {
        try {
            Posicion atacante = mechSeleccionado;
            partida.atacar(atacante, objetivo);
            mechsMovidosSinAtacar.remove(atacante);
            mechsMovidosSinAtacar.removeIf(pos -> !hayMechEn(pos));
            if (atacante.equals(ultimoMechMovido) || (ultimoMechMovido != null && !hayMechEn(ultimoMechMovido))) {
                ultimoMechMovido = null;
            }
            limpiarSeleccion();
            barra.mostrarMensaje("💥 ¡Ataque ejecutado!");
            refrescar();
        } catch (RuntimeException e) {
            System.err.println("Error al atacar: " + e);
            barra.mostrarMensaje("Objetivo fuera de alcance.");
            refrescar();
        }
    }

    private boolean hayMechEn(Posicion posicion) {
        return partida.hayUnidadEn(posicion) && partida.unidadEn(posicion).startsWith("Mech");
    }

    private boolean esFaseDelJugador() {
        return partida.resultado() == ResultadoPartida.EN_CURSO;
    }

    private void limpiarSeleccion() {
        mechSeleccionado = null;
        casillaInspeccionada = null;
        apuntandoArma = false;
        movimientosDisponibles = List.of();
        objetivosDisponibles = List.of();
    }

    public void avanzarFase() {
        mechsMovidosSinAtacar.clear();
        ultimoMechMovido = null;
        limpiarSeleccion();

        partida.avanzarFase();
        partida.avanzarFase();

        if (partida.resultado() == ResultadoPartida.EN_CURSO) {
            partida.avanzarFase();
            partida.avanzarFase();
            barra.mostrarMensaje("Turno " + partida.numeroDeTurno() + ": los Veks se movieron y anunciaron nuevos ataques.");
        }

        refrescar();
    }

    public void mostrarMensaje(String texto) {
        barra.mostrarMensaje(texto);
    }

    private void refrescar() {
        ResultadoPartida resultado = partida.resultado();
        String nombreDeFase = "Tu Turno";

        if (resultado != ResultadoPartida.EN_CURSO) {
            nombreDeFase = "Fin de Partida";
            botonTerminarTurno.setDisable(true);
            limpiarSeleccion();

            boolean esVictoria = resultado == ResultadoPartida.VICTORIA;
            tituloResultado.setText(esVictoria ? "🏆 ¡VICTORIA!" : "💥 DERROTA");
            resumenResultado.setText(
                    "⚡ Red Eléctrica final: " + partida.energiaDeLaRed() + " / 5\n"
                            + "☠ Veks eliminados: " + partida.vekEliminados()
            );
            cartelFinDePartida.setStyle(
                    "-fx-background-color: rgba(15, 23, 42, 0.96);"
                            + "-fx-border-color: " + (esVictoria ? "#facc15;" : "#ef4444;")
                            + "-fx-border-width: 3;"
                            + "-fx-background-radius: 12;"
                            + "-fx-border-radius: 12;"
            );
            cartelFinDePartida.setVisible(true);
            barra.mostrarMensaje(esVictoria ? "¡Misión cumplida! La ciudad sobrevivió." : "La ciudad cayó ante los Veks.");
        } else {
            cartelFinDePartida.setVisible(false);
        }

        boolean puedeDeshacerAhora = posicionCandidataADeshacer() != null;
        tablero.actualizar(partida, mechSeleccionado, movimientosDisponibles, objetivosDisponibles);
        panelAcciones.actualizar(
                partida,
                casillaInspeccionada,
                esFaseDelJugador(),
                apuntandoArma,
                puedeDeshacerAhora
        );
        barra.actualizar(partida, nombreDeFase);
    }
}