package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public class FabricaIconosVista {

    public static Node iconoTerreno(String terreno) {
        switch (terreno) {
            case "Edificio":
                return dibujarEdificio();
            case "EdificioDestruido":
                return dibujarRuinas();
            case "Montania":
                return dibujarMontania();
            case "Agua":
                return dibujarAgua();
            case "Acido":
                return dibujarAcido();
            default:
                return new Pane();
        }
    }

    public static Node iconoVistaPrevia(Partida partida, Posicion pos) {
        Node base;
        if (pos == null) {
            base = new Pane();
        } else if (partida.hayUnidadEn(pos)) {
            base = dibujarUnidad(partida.unidadEn(pos));
        } else {
            String terreno = partida.terrenoEn(pos);
            base = terreno.equals("Suelo") ? crearBaldosaSuelo() : iconoTerreno(terreno);
        }
        base.setScaleX(1.25);
        base.setScaleY(1.25);

        StackPane caja = new StackPane(base);
        caja.setMinSize(54, 48);
        caja.setPrefSize(54, 48);
        caja.setMaxSize(54, 48);
        caja.setStyle(
                "-fx-background-color: #0b1120;"
                        + "-fx-border-color: #334155;"
                        + "-fx-border-width: 1.5;"
                        + "-fx-background-radius: 6;"
                        + "-fx-border-radius: 6;"
        );
        return caja;
    }

    private static Node crearBaldosaSuelo() {
        Rectangle r = new Rectangle(24, 24, Color.web("#cbd5e1"));
        r.setArcWidth(4);
        r.setArcHeight(4);
        return r;
    }

    public static Node iconoUnidadConVida(String tipoUnidad, int vida, boolean contaminada) {
        Node dibujo = dibujarUnidad(tipoUnidad);

        HBox barraVida = new HBox(2);
        barraVida.setAlignment(Pos.CENTER);
        Color colorBarra = contaminada
                ? Color.web("#a855f7")
                : (tipoUnidad.startsWith("Mech") ? Color.web("#22c55e") : Color.web("#ef4444"));

        for (int i = 0; i < vida; i++) {
            Rectangle bloque = new Rectangle(8, 5, colorBarra);
            bloque.setStroke(Color.WHITE);
            bloque.setStrokeWidth(0.8);
            barraVida.getChildren().add(bloque);
        }

        VBox contenedor = new VBox(2, dibujo, barraVida);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setMouseTransparent(true);
        return contenedor;
    }

    // Cráter oscuro en la tierra con grietas y flecha saliendo hacia arriba
    public static Node iconoEmergencia() {
        Pane p = new Pane();
        p.setMaxSize(40, 34);

        Line g1 = crearGrieta(5, 24, 12, 22);
        Line g2 = crearGrieta(28, 22, 35, 25);
        Line g3 = crearGrieta(9, 29, 15, 25);
        Line g4 = crearGrieta(25, 25, 31, 29);

        Ellipse bordePozo = new Ellipse(20, 23, 13, 5.5);
        bordePozo.setFill(Color.web("#451a03"));
        bordePozo.setStroke(Color.web("#f59e0b"));
        bordePozo.setStrokeWidth(1.5);

        Ellipse huecoOscuro = new Ellipse(20, 23.5, 9.5, 3.5);
        huecoOscuro.setFill(Color.web("#0c0a09"));

        Polygon flechaArriba = new Polygon(
                20, 4,
                28, 13,
                23, 13,
                23, 23,
                17, 23,
                17, 13,
                12, 13
        );
        flechaArriba.setFill(Color.web("#fb923c"));
        flechaArriba.setStroke(Color.web("#7c2d12"));
        flechaArriba.setStrokeWidth(1.2);

        p.getChildren().addAll(g1, g2, g3, g4, bordePozo, huecoOscuro, flechaArriba);
        p.setMouseTransparent(true);
        return p;
    }

    private static Line crearGrieta(double x1, double y1, double x2, double y2) {
        Line l = new Line(x1, y1, x2, y2);
        l.setStroke(Color.web("#78350f"));
        l.setStrokeWidth(1.6);
        return l;
    }

    private static Rectangle rect(double x, double y, double ancho, double alto, String colorHex) {
        Rectangle r = new Rectangle(x, y, ancho, alto);
        r.setFill(Color.web(colorHex));
        return r;
    }

    private static Node dibujarEdificio() {
        Pane p = new Pane();
        p.setMaxSize(42, 38);

        Rectangle torre1 = rect(4, 6, 16, 30, "#475569");
        torre1.setStroke(Color.web("#1e293b"));

        Rectangle torre2 = rect(22, 13, 15, 23, "#64748b");
        torre2.setStroke(Color.web("#1e293b"));

        p.getChildren().addAll(torre1, torre2);

        int[][] ventanas = {{7, 10}, {13, 10}, {7, 18}, {13, 18}, {7, 26}, {25, 17}, {31, 17}, {25, 25}};
        for (int[] v : ventanas) {
            p.getChildren().add(rect(v[0], v[1], 4, 4, "#fde047"));
        }
        p.setMouseTransparent(true);
        return p;
    }

    private static Node dibujarRuinas() {
        Pane p = new Pane();
        p.setMaxSize(42, 36);
        Polygon escombro1 = new Polygon(4, 34, 10, 22, 18, 27, 22, 34);
        escombro1.setFill(Color.web("#52525b"));
        Polygon escombro2 = new Polygon(19, 34, 27, 20, 37, 34);
        escombro2.setFill(Color.web("#71717a"));
        p.getChildren().addAll(escombro1, escombro2);
        p.setMouseTransparent(true);
        return p;
    }

    private static Node dibujarMontania() {
        Pane p = new Pane();
        p.setMaxSize(44, 38);

        Polygon roca = new Polygon(2, 36, 22, 4, 42, 36);
        roca.setFill(Color.web("#78716c"));
        roca.setStroke(Color.web("#44403c"));

        Polygon nieve = new Polygon(15, 15, 22, 4, 29, 15, 25, 18, 22, 14, 19, 18);
        nieve.setFill(Color.web("#f8fafc"));

        p.getChildren().addAll(roca, nieve);
        p.setMouseTransparent(true);
        return p;
    }

    private static Node dibujarAgua() {
        Pane p = new Pane();
        p.setMaxSize(40, 30);
        Rectangle ola1 = rect(6, 9, 24, 3.5, "#2563eb");
        ola1.setArcWidth(4);
        ola1.setArcHeight(4);
        Rectangle ola2 = rect(11, 18, 24, 3.5, "#3b82f6");
        ola2.setArcWidth(4);
        ola2.setArcHeight(4);
        p.getChildren().addAll(ola1, ola2);
        p.setMouseTransparent(true);
        return p;
    }

    private static Node dibujarAcido() {
        Pane p = new Pane();
        p.setMaxSize(40, 30);
        Circle b1 = new Circle(13, 18, 5, Color.web("#d9f99d"));
        b1.setStroke(Color.web("#3f6212"));
        Circle b2 = new Circle(25, 12, 4, Color.web("#ecfccb"));
        b2.setStroke(Color.web("#3f6212"));
        Circle b3 = new Circle(27, 22, 3, Color.web("#d9f99d"));
        b3.setStroke(Color.web("#3f6212"));
        p.getChildren().addAll(b1, b2, b3);
        p.setMouseTransparent(true);
        return p;
    }

    private static Node dibujarUnidad(String tipo) {
        Pane p = new Pane();
        p.setMinSize(38, 28);
        p.setPrefSize(38, 28);
        p.setMaxSize(38, 28);

        switch (tipo) {
            case "MechCombate": {
                Rectangle cuerpo = rect(9, 4, 20, 20, "#2563eb");
                cuerpo.setArcWidth(6);
                cuerpo.setArcHeight(6);
                cuerpo.setStroke(Color.WHITE);
                cuerpo.setStrokeWidth(1.5);
                Rectangle visor = rect(13, 8, 12, 5, "#67e8f9");
                Rectangle punoIzq = rect(3, 11, 6, 10, "#1d4ed8");
                punoIzq.setStroke(Color.WHITE);
                Rectangle punoDer = rect(29, 11, 6, 10, "#1d4ed8");
                punoDer.setStroke(Color.WHITE);
                p.getChildren().addAll(punoIzq, punoDer, cuerpo, visor);
                break;
            }
            case "MechCanon": {
                Rectangle oruga = rect(5, 16, 26, 9, "#1d4ed8");
                oruga.setArcWidth(5);
                oruga.setArcHeight(5);
                oruga.setStroke(Color.WHITE);
                Rectangle torreta = rect(9, 7, 16, 11, "#3b82f6");
                torreta.setArcWidth(4);
                torreta.setArcHeight(4);
                torreta.setStroke(Color.WHITE);
                torreta.setStrokeWidth(1.5);
                Rectangle canon = rect(24, 10, 12, 4.5, "#94a3b8");
                canon.setStroke(Color.WHITE);
                canon.setStrokeWidth(0.7);
                Rectangle visor = rect(13, 10, 8, 4, "#67e8f9");
                p.getChildren().addAll(oruga, canon, torreta, visor);
                break;
            }
            case "MechArtilleria": {
                Rectangle base = rect(6, 17, 24, 8, "#1d4ed8");
                base.setArcWidth(4);
                base.setArcHeight(4);
                base.setStroke(Color.WHITE);
                Rectangle cabina = rect(8, 10, 13, 9, "#3b82f6");
                cabina.setStroke(Color.WHITE);
                Rectangle tubo = rect(18, 4, 14, 6, "#60a5fa");
                tubo.setRotate(-32);
                tubo.setStroke(Color.WHITE);
                Circle punta = new Circle(29, 4, 2.5, Color.web("#fb923c"));
                p.getChildren().addAll(tubo, punta, base, cabina);
                break;
            }
            case "Saltador": {
                Polygon patas = new Polygon(4, 24, 19, 10, 34, 24, 28, 24, 19, 16, 10, 24);
                patas.setFill(Color.web("#881337"));
                Ellipse cuerpo = new Ellipse(19, 15, 10, 8);
                cuerpo.setFill(Color.web("#e11d48"));
                cuerpo.setStroke(Color.web("#ffe4e6"));
                cuerpo.setStrokeWidth(1.0);
                Circle ojo1 = new Circle(15, 13, 2, Color.web("#fde047"));
                Circle ojo2 = new Circle(23, 13, 2, Color.web("#fde047"));
                p.getChildren().addAll(patas, cuerpo, ojo1, ojo2);
                break;
            }
            case "Luciernaga": {
                Circle colaAcida = new Circle(27, 16, 7, Color.web("#a3e635"));
                colaAcida.setStroke(Color.web("#365314"));
                colaAcida.setStrokeWidth(1.3);
                Ellipse torax = new Ellipse(15, 15, 9, 7);
                torax.setFill(Color.web("#be123c"));
                torax.setStroke(Color.web("#ffe4e6"));
                torax.setStrokeWidth(1.0);
                Circle ojo1 = new Circle(10, 13, 2, Color.web("#fde047"));
                Circle ojo2 = new Circle(10, 18, 2, Color.web("#fde047"));
                p.getChildren().addAll(colaAcida, torax, ojo1, ojo2);
                break;
            }
            default: {
                Ellipse alaIzq = new Ellipse(11, 9, 8, 4.5);
                alaIzq.setRotate(-20);
                alaIzq.setFill(Color.web("#f1f5f9", 0.92));
                alaIzq.setStroke(Color.web("#64748b"));
                Ellipse alaDer = new Ellipse(27, 9, 8, 4.5);
                alaDer.setRotate(20);
                alaDer.setFill(Color.web("#f1f5f9", 0.92));
                alaDer.setStroke(Color.web("#64748b"));
                Polygon cuerpo = new Polygon(19, 5, 25, 15, 19, 26, 13, 15);
                cuerpo.setFill(Color.web("#ea580c"));
                cuerpo.setStroke(Color.web("#ffedd5"));
                cuerpo.setStrokeWidth(1.0);
                Circle ojo1 = new Circle(16, 12, 1.8, Color.web("#fef08a"));
                Circle ojo2 = new Circle(22, 12, 1.8, Color.web("#fef08a"));
                p.getChildren().addAll(alaIzq, alaDer, cuerpo, ojo1, ojo2);
                break;
            }
        }
        return p;
    }
}