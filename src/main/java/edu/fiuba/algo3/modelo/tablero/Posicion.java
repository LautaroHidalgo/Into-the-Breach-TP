package edu.fiuba.algo3.modelo.tablero;

import java.util.Objects;

public class Posicion implements Comparable<Posicion> {

    private final int fila;
    private final int columna;

    public Posicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int distanciaACelda(Posicion otra) {
        return otra.distanciaACoordenadas(this.fila, this.columna);
    }

    private int distanciaACoordenadas(int fil, int col) {
        return Math.abs(fila - fil) + Math.abs(columna - col);
    }

    public boolean esIgualA(Posicion otra) {
        return otra.compararme(fila, columna);
    }

    private boolean compararme(int fil, int col) {
        return fila == fil && columna == col;
    }

    @Override
    public boolean equals(Object otro) {
        if (!(otro instanceof Posicion)) {
            return false;
        }
        return esIgualA((Posicion) otro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fila, columna);
    }

    public Posicion obtenerAdyacente(Direccion direccion) {
        return direccion.desplazar(fila, columna);
    }

    public boolean estaAlineadaCon(Posicion otra) {
        return otra.alineadaConCoordenadas(fila, columna);
    }

    private boolean alineadaConCoordenadas(int fil, int col) {
        return (fila == fil) != (columna == col);
    }

    public Direccion direccionHacia(Posicion otra) {
        return otra.direccionDesde(fila, columna);
    }

    private Direccion direccionDesde(int fil, int col) {
        return Direccion.entre(fil, col, fila, columna);
    }

    @Override
    public int compareTo(Posicion otra) {
        if (this.fila != otra.fila) {
            return Integer.compare(this.fila, otra.fila);
        }
        return Integer.compare(this.columna, otra.columna);
    }

    @Override
    public String toString() {
        return "(" + fila + ", " + columna + ")";
    }
}