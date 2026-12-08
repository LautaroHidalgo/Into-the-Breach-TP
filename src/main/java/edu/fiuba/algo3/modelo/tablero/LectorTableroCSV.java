package edu.fiuba.algo3.modelo.tablero;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.edificio.*;
import edu.fiuba.algo3.modelo.tablero.excepciones.TableroInvalidoException;

public class LectorTableroCSV {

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

        List<Casilla> listaCasillas = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(new FileReader(mapa))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                for (String simbolo : linea.split(",")) {
                    Function<RedElectrica, Terreno> constructor = FABRICA_TERRENOS.get(simbolo.trim());
                    if (constructor != null) {
                        listaCasillas.add(new Casilla(constructor.apply(redElectrica)));
                    }
                }
            }
        } catch (IOException e) {
            throw new TableroInvalidoException("No se pudo leer el mapa: " + e.getMessage());
        }
        return listaCasillas;
    }
}