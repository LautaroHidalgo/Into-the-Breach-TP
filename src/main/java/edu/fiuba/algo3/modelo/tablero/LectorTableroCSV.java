package edu.fiuba.algo3.modelo.tablero;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.*;
import edu.fiuba.algo3.modelo.tablero.excepciones.TableroInvalidoException;

public class LectorTableroCSV {

    private static final int TAMANIO = 8;

    private static final Map<String, Function<RedElectrica, Terreno>> FABRICA_TERRENOS = Map.of(
            "S", red -> new Suelo(),
            "A", red -> new Agua(),
            "E", Edificio::new,
            "M", red -> new Montania(),
            "C", red -> new Acido()
    );

    public List<Casilla> transformarArchivo(File mapa, RedElectrica redElectrica) {
        if (mapa == null) {
            throw new IllegalArgumentException("Mapa inexistente");
        }
        try (FileReader archivo = new FileReader(mapa)) {
            return transformar(archivo, redElectrica);
        } catch (IOException e) {
            throw new TableroInvalidoException("No se pudo leer el mapa: " + e.getMessage());
        }
    }

    public List<Casilla> transformar(Reader origen, RedElectrica redElectrica) {
        if (origen == null) {
            throw new IllegalArgumentException("Mapa inexistente");
        }

        List<Casilla> listaCasillas = new ArrayList<>();
        int filasLeidas = 0;

        try (BufferedReader lector = new BufferedReader(origen)) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                filasLeidas++;
                agregarFila(linea, redElectrica, listaCasillas);
            }
        } catch (IOException e) {
            throw new TableroInvalidoException("No se pudo leer el mapa: " + e.getMessage());
        }

        if (filasLeidas != TAMANIO) {
            throw new TableroInvalidoException("El tablero debe tener 8 filas");
        }
        return listaCasillas;
    }

    private void agregarFila(String linea, RedElectrica redElectrica, List<Casilla> listaCasillas) {
        String[] simbolos = linea.split(",", -1);
        if (simbolos.length != TAMANIO) {
            throw new TableroInvalidoException("Cada fila del tablero debe tener 8 columnas");
        }
        for (String simbolo : simbolos) {
            listaCasillas.add(crearCasilla(simbolo.trim(), redElectrica));
        }
    }

    private Casilla crearCasilla(String simbolo, RedElectrica redElectrica) {
        Function<RedElectrica, Terreno> constructor = FABRICA_TERRENOS.get(simbolo);
        if (constructor == null) {
            throw new TableroInvalidoException("Símbolo de terreno inválido: " + simbolo);
        }
        return new Casilla(constructor.apply(redElectrica));
    }
}