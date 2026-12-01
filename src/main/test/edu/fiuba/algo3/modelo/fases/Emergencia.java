package edu.fiuba.algo3.modelo.fases;

import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidades.vek.*;
import javafx.scene.effect.Light.Point;

/**
 * Emergencia
 */
public class Emergencia {
    private GeneradorVeks generador;

    public Emergencia(){
        this.generador = new GeneradorVeks();
    }
    
    public void spawnearVeks(Tablero tablero) {

        String contenido = Files.readString(Paths.get("emergencia.json"));

        JSONObject raiz = new JSONObject(contenido);
        JSONObject spawnsJson = raiz.getJSONObject("puntosDeSpawn");

        Map<String, Point> puntosDeSpawn = new HashMap<>();

        for (String enemigo : spawnsJson.keySet()) {
            String textoCoords = spawnsJson.getString(enemigo);
            String[] partes = textoCoords.split(",");

            int x = Integer.parseInt(partes[0].trim());
            int y = Integer.parseInt(partes[1].trim());

            puntosDeSpawn.put(enemigo, new Point(x, y));
        }

        Posicion posicionAvispon = ::new Posicion(0, 0);
        Posicion posicionLuciernaga = new Posicion(0, 0);
        Posicion posicionSaltador = new Posicion(0, 0);

        tablero.posicionarUnidad(posicionAvispon, new Avispon());
        tablero.posicionarUnidad(posicionLuciernaga, new Luciernaga());
        tablero.posicionarUnidad(posicionSaltador, new Saltador());

    }

}
