package edu.fiuba.algo3.repositorios;

import edu.fiuba.algo3.modelo.fases.LectorEmergencias;
import edu.fiuba.algo3.modelo.tablero.Posicion;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class LectorEmergenciasJSON implements LectorEmergencias {

    @Override
    public Map<Posicion, String> leer(String ruta) throws IOException {
        Map<Posicion, String> puntosDeSpawn = new LinkedHashMap<>();

        try (FileReader archivo = new FileReader(ruta)) {
            JSONObject raiz = (JSONObject) new JSONParser().parse(archivo);
            JSONArray datos = (JSONArray) raiz.get("emergencias");

            for (Object elemento : datos) {
                JSONObject dato = (JSONObject) elemento;
                String tipo = (String) dato.get("tipo");
                int fila = ((Number) dato.get("fila")).intValue();
                int columna = ((Number) dato.get("columna")).intValue();
                puntosDeSpawn.put(new Posicion(fila, columna), tipo);
            }
        } catch (ParseException e) {
            throw new IOException("JSON de emergencias invalido", e);
        }

        return puntosDeSpawn;
    }
}