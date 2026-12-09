
package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.scene.control.Button;

public class BotonCasillaVista extends Button {

    private static final int TAMANIO = 70;

    private final Posicion posicion;

    public BotonCasillaVista(Posicion posicion) {
        this.posicion = posicion;

        setMinSize(TAMANIO, TAMANIO);
        setPrefSize(TAMANIO, TAMANIO);
        setMaxSize(TAMANIO, TAMANIO);
        setWrapText(true);
    }

    public Posicion posicion() {
        return posicion;
    }

    public void actualizar(Partida partida) {
        actualizar(partida, false);
    }

    public void actualizar(Partida partida, boolean destinoMovimiento) {

        String terreno = partida.terrenoEn(posicion);
        String texto = nombreCorto(terreno);

        String borde =
                "-fx-border-color: #555555; -fx-border-width: 1;";

        if (partida.hayUnidadEn(posicion)) {

            String unidad = partida.unidadEn(posicion);

            texto += "\n" + siglas(unidad)
                    + " ♥" + partida.vidaUnidadEn(posicion);

            if (partida.estaContaminadaEn(posicion)) {
                texto += " (C)";
            }

            borde = esMech(unidad)
                    ? "-fx-border-color: #0050c8; -fx-border-width: 3;"
                    : "-fx-border-color: #c80000; -fx-border-width: 3;";
        }

        if (destinoMovimiento) {
            texto += "\n[MOVER]";
            borde =
                    "-fx-border-color: #e09000; -fx-border-width: 4;";
        }

        setText(texto);

        setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: black;"
                        + "-fx-background-radius: 0;"
                        + "-fx-background-color: " + colorDeFondo(terreno) + ";"
                        + borde
        );
    }

    private String nombreCorto(String terreno) {
        switch (terreno) {
            case "Suelo":
                return "Suelo";
            case "Agua":
                return "Agua";
            case "Acido":
                return "Ácido";
            case "Montania":
                return "Montaña";
            case "Edificio":
                return "Edificio";
            case "EdificioDestruido":
                return "Edif. X";
            default:
                return terreno;
        }
    }

    private String colorDeFondo(String terreno) {
        switch (terreno) {
            case "Agua":
                return "#a8d0f0";
            case "Acido":
                return "#c9e87c";
            case "Montania":
                return "#b8a58c";
            case "Edificio":
                return "#e0e0e0";
            case "EdificioDestruido":
                return "#9a9a9a";
            default:
                return "#f5f5f5";
        }
    }

    private boolean esMech(String unidad) {
        return unidad.startsWith("Mech");
    }

    private String siglas(String unidad) {
        switch (unidad) {
            case "MechCombate":
                return "MC";
            case "MechCanon":
                return "MK";
            case "MechArtilleria":
                return "MA";
            case "Saltador":
                return "SAL";
            case "Luciernaga":
                return "LUC";
            case "Avispon":
                return "AVI";
            default:
                return "?";
        }
    }
}
