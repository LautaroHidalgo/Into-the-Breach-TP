
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ApuntarArmaHandler;
import edu.fiuba.algo3.controllers.DeshacerMovimientoHandler;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class PanelAccionesVista extends VBox {

    private final StackPane contenedorPreview = new StackPane();
    private final Label nombre = new Label("NINGUNA");
    private final Label corazonesVida = new Label("—");
    private final Label badgeSalud = new Label("");
    private final Label chipStats = new Label("Tocá una casilla");
    private final Label bannerAlerta = new Label("");

    private final Button botonMover = new Button("▶  MOVER");
    private final Button botonAtacar = new Button("🎯  ATACAR");
    private final Button botonDeshacer = new Button("🔒  DESHACER");

    public PanelAccionesVista(PantallaPartidaVista pantalla) {
        super(8);
        setPadding(new Insets(12));
        setMinWidth(330);
        setMaxWidth(330);
        setStyle(
                "-fx-background-color: #171326;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;"
        );
        setEffect(new DropShadow(14, Color.rgb(0, 0, 0, 0.45)));

        nombre.setStyle("-fx-font-size: 18.5px; -fx-font-weight: bold; -fx-text-fill: #f8fafc;");
        nombre.setWrapText(true);
        corazonesVida.setStyle("-fx-font-size: 15.5px; -fx-font-weight: bold; -fx-text-fill: #4ade80;");
        badgeSalud.setWrapText(true);

        VBox columnaTitulo = new VBox(4, nombre, corazonesVida, badgeSalud);
        columnaTitulo.setAlignment(Pos.CENTER_LEFT);

        HBox cabecera = new HBox(12, contenedorPreview, columnaTitulo);
        cabecera.setAlignment(Pos.CENTER_LEFT);

        chipStats.setStyle(
                "-fx-background-color: #100D1C;" +
                        "-fx-text-fill: #eee7f5;" +
                        "-fx-font-size: 14.5px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 8 10 8 10;" +
                        "-fx-background-radius: 6;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-radius: 6;"
        );
        chipStats.setMaxWidth(Double.MAX_VALUE);
        chipStats.setWrapText(true);

        bannerAlerta.setWrapText(true);
        bannerAlerta.setMaxWidth(Double.MAX_VALUE);
        bannerAlerta.setVisible(false);
        bannerAlerta.setManaged(false);

        VBox tarjetaInspector = new VBox(7, cabecera, chipStats, bannerAlerta);
        tarjetaInspector.setPadding(new Insets(10));
        tarjetaInspector.setStyle(
                "-fx-background-color: #21182F;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-radius: 8;"
        );

        configurarBoton(botonMover, "#49365F");
        botonMover.setOnAction(new ApuntarArmaHandler(pantalla, false));

        configurarBoton(botonAtacar, "#49365F");
        botonAtacar.setOnAction(new ApuntarArmaHandler(pantalla, true));

        configurarBoton(botonDeshacer, "#49365F");
        botonDeshacer.setOnAction(new DeshacerMovimientoHandler(pantalla));

        VBox cajaBotones = new VBox(7, botonMover, botonAtacar, botonDeshacer);

        Label tituloGuia = new Label("REFERENCIAS");
        tituloGuia.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #B99AE8;");

        VBox tarjetaSimbolos = new VBox(
                5,
                filaSimbolo("#7546B8", "MECH", "Tus 3 robots"),
                filaSimbolo("#e11d48", "VEK", "Enemigos"),
                filaSimbolo("#dc2626", "!1°", "Ataque Vek (orden)"),
                filaSimbolo("#b45309", "⬆ VEK", "Sale Vek del pozo"),
                filaSimbolo("#7136A5", "☣", "Contaminado (daño x2)"),
                filaSimbolo("#49365F", "🏢 1♥", "Si cae: -1 ⚡ Red")
        );
        tarjetaSimbolos.setPadding(new Insets(9, 10, 9, 10));
        tarjetaSimbolos.setStyle(
                "-fx-background-color: #21182F;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #49365F;" +
                        "-fx-border-radius: 8;"
        );

        getChildren().addAll(tarjetaInspector, cajaBotones, tituloGuia, tarjetaSimbolos);
        limpiarDatos(null);
    }

    private void configurarBoton(Button boton, String colorHex) {
        boton.setMaxWidth(Double.MAX_VALUE);
        aplicarEstiloBoton(boton, colorHex);
        boton.setDisable(true);
    }

    private void aplicarEstiloBoton(Button boton, String colorHex) {
        boton.setStyle(
                "-fx-background-color: " + colorHex + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 7 12 7 12;" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;"
        );
    }

    private HBox filaSimbolo(String colorBadge, String badgeTexto, String explicacion) {
        Label badge = new Label(badgeTexto);
        badge.setMinWidth(68);
        badge.setAlignment(Pos.CENTER);
        badge.setStyle(
                "-fx-background-color: " + colorBadge + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 2 6 2 6;" +
                        "-fx-background-radius: 4;"
        );
        Label desc = new Label(explicacion);
        desc.setStyle("-fx-text-fill: #eee7f5; -fx-font-size: 14px;");
        HBox fila = new HBox(10, badge, desc);
        fila.setAlignment(Pos.CENTER_LEFT);
        return fila;
    }

    public void actualizar(
            Partida partida,
            Posicion pos,
            boolean faseJugador,
            boolean apuntandoArma,
            boolean puedeDeshacerAhora
    ) {
        actualizarBotonDeshacer(partida, puedeDeshacerAhora);

        if (pos == null) {
            limpiarDatos(partida);
            return;
        }

        contenedorPreview.getChildren().setAll(FabricaIconosVista.iconoVistaPrevia(partida, pos));
        actualizarBannerAlerta(partida, pos);

        if (partida.hayUnidadEn(pos)) {
            String tipo = partida.unidadEn(pos);
            int hp = partida.vidaUnidadEn(pos);
            boolean contam = partida.estaContaminadaEn(pos);
            boolean esMech = tipo.startsWith("Mech");

            nombre.setText(nombreCortoGamer(tipo));
            corazonesVida.setText("♥ ".repeat(Math.max(0, hp)) + "(" + hp + " HP)");
            corazonesVida.setStyle(
                    "-fx-font-size: 15.5px; -fx-font-weight: bold; -fx-text-fill: " +
                            (esMech ? "#4ade80;" : "#fb7185;")
            );

            badgeSalud.setVisible(true);
            badgeSalud.setManaged(true);
            if (contam) {
                badgeSalud.setText("☣ CONTAMINADO (daño x2)");
                badgeSalud.setStyle("-fx-background-color: #7136A5; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 2 7 2 7; -fx-background-radius: 4;");
            } else {
                badgeSalud.setText("✔ SANO");
                badgeSalud.setStyle("-fx-background-color: #065f46; -fx-text-fill: #a7f3d0; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 2 7 2 7; -fx-background-radius: 4;");
            }

            chipStats.setText(statsArmaGamer(tipo));

            if (esMech) {
                boolean habilitarMover = faseJugador && partida.unidadPuedeMoverseEn(pos) && apuntandoArma;
                boolean habilitarAtacar = faseJugador && partida.unidadPuedeAtacarEn(pos) && !apuntandoArma;
                actualizarEstadoBotonAccion(botonMover, habilitarMover, "#7952B5");
                actualizarEstadoBotonAccion(botonAtacar, habilitarAtacar, "#B65B83");
            } else {
                actualizarEstadoBotonAccion(botonMover, false, "#7952B5");
                actualizarEstadoBotonAccion(botonAtacar, false, "#B65B83");
            }
        } else {
            String terreno = partida.terrenoEn(pos);
            nombre.setText(tituloTerrenoGamer(terreno));
            corazonesVida.setText(terreno.equals("Edificio") ? "♥ 1 HP" : "TERRENO");
            corazonesVida.setStyle("-fx-font-size: 14.5px; -fx-font-weight: bold; -fx-text-fill: #B99AE8;");
            badgeSalud.setVisible(false);
            badgeSalud.setManaged(false);
            chipStats.setText(statsTerrenoGamer(terreno));
            actualizarEstadoBotonAccion(botonMover, false, "#7952B5");
            actualizarEstadoBotonAccion(botonAtacar, false, "#B65B83");
        }
    }

    private void actualizarEstadoBotonAccion(Button boton, boolean habilitado, String colorActivo) {
        boton.setDisable(!habilitado);
        aplicarEstiloBoton(boton, habilitado ? colorActivo : "#49365F");
    }

    private void actualizarBotonDeshacer(Partida partida, boolean puedeDeshacerAhora) {
        botonDeshacer.setDisable(!puedeDeshacerAhora);
        if (puedeDeshacerAhora) {
            botonDeshacer.setText("↩  DESHACER");
            aplicarEstiloBoton(botonDeshacer, "#8052C7");
        } else if (partida != null && !partida.deshacerDisponible()) {
            botonDeshacer.setText("🔒  DESHACER (USADO)");
            aplicarEstiloBoton(botonDeshacer, "#49365F");
        } else {
            botonDeshacer.setText("🔒  DESHACER");
            aplicarEstiloBoton(botonDeshacer, "#49365F");
        }
    }

    private void actualizarBannerAlerta(Partida partida, Posicion pos) {
        String orden = TableroVista.formatearOrdenDeAtaques(pos, partida.posicionesAtaquesAnunciados());
        boolean emerge = partida.posicionesEmergenciasAnunciadas().contains(pos);

        if (orden.isEmpty() && !emerge) {
            bannerAlerta.setVisible(false);
            bannerAlerta.setManaged(false);
            return;
        }

        StringBuilder sb = new StringBuilder();
        String color = "#b45309";
        if (!orden.isEmpty()) {
            sb.append("⚠ BLANCO VEK (").append(orden).append(")");
            color = "#dc2626";
        }
        if (emerge) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append("⬆ SALE VEK (TAPAR = 1 DAÑO)");
        }

        bannerAlerta.setText(sb.toString());
        bannerAlerta.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 6 8 6 8;" +
                        "-fx-background-radius: 5;"
        );
        bannerAlerta.setVisible(true);
        bannerAlerta.setManaged(true);
    }

    private void limpiarDatos(Partida partida) {
        contenedorPreview.getChildren().setAll(FabricaIconosVista.iconoVistaPrevia(partida, null));
        nombre.setText("SIN SELECCIÓN");
        corazonesVida.setText("—");
        corazonesVida.setStyle("-fx-font-size: 14.5px; -fx-text-fill: #B99AE8;");
        badgeSalud.setVisible(false);
        badgeSalud.setManaged(false);
        bannerAlerta.setVisible(false);
        bannerAlerta.setManaged(false);
        chipStats.setText("Tocá un robot o casilla");
        actualizarEstadoBotonAccion(botonMover, false, "#7952B5");
        actualizarEstadoBotonAccion(botonAtacar, false, "#B65B83");
    }

    private String nombreCortoGamer(String unidad) {
        switch (unidad) {
            case "MechCombate":
                return "MECH COMBATE";
            case "MechCanon":
                return "MECH CAÑÓN";
            case "MechArtilleria":
                return "MECH ARTILLERÍA";
            case "Saltador":
                return "SALTADOR";
            case "Luciernaga":
                return "LUCIÉRNAGA";
            case "Avispon":
                return "AVISPÓN";
            default:
                return unidad.toUpperCase();
        }
    }

    private String statsArmaGamer(String unidad) {
        switch (unidad) {
            case "MechCombate":
                return "🥊 PUÑO: 2 DAÑO  |  💨 EMPUJA\n📏 Alcance: 1 (al lado)";
            case "MechCanon":
                return "💥 CAÑÓN: 1 DAÑO  |  💨 EMPUJA\n📏 Alcance: Línea recta";
            case "MechArtilleria":
                return "🚀 ARCO: 1 DAÑO  |  💢 EMPUJA VECINOS\n📏 Alcance: 2+ (salta muros)";
            case "Saltador":
                return "🦷 MORDIDA: 2 DAÑO\n📏 Alcance: 1 (al lado)";
            case "Luciernaga":
                return "🧪 ESCUPITAJO: 1 DAÑO + ☣\n📏 Alcance: Línea recta";
            case "Avispon":
                return "🪽 VUELA  |  🪡 PICADURA: 1 DAÑO\n📏 Alcance: 1 (al lado)";
            default:
                return "";
        }
    }

    private String tituloTerrenoGamer(String terreno) {
        switch (terreno) {
            case "Edificio":
                return "EDIFICIO CIUDAD";
            case "EdificioDestruido":
                return "RUINAS";
            case "Montania":
                return "MONTAÑA";
            case "Agua":
                return "AGUA";
            case "Acido":
                return "ÁCIDO";
            default:
                return "SUELO";
        }
    }

    private String statsTerrenoGamer(String terreno) {
        switch (terreno) {
            case "Edificio":
                return "⚡ Si recibe daño: -1 Red Eléctrica";
            case "EdificioDestruido":
                return "✔ Escombros transitables";
            case "Montania":
                return "⛰ Indestructible  |  💥 Choque: 1 daño";
            case "Agua":
                return "🌊 Ahoga Vek tierra  |  🚫 Mech no ataca";
            case "Acido":
                return "☣ Contamina terrestres (daño x2)";
            default:
                return "✔ Terreno libre";
        }
    }
}
