package edu.fiuba.algo3.modelo.fases;

import org.json.JSONObject;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.vek.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class GeneradorVeks {

    private static final Map<String, Supplier<Vek>> FABRICA_VEKS = new HashMap<>();

    static {
        FABRICA_VEKS.put("Avispon", Avispon::new);
        FABRICA_VEKS.put("Luciernaga", Luciernaga::new);
        FABRICA_VEKS.put("Saltador", Saltador::new);
    }

    public void spawnearVeks(Tablero tablero) throws Exception {
        String contenido = Files.readString(Paths.get("emergencia.json"));
        JSONObject raiz = new JSONObject(contenido);
        JSONObject spawnsJson = raiz.getJSONObject("puntosDeSpawn");

        // 2. Un único bucle lee, instancia y posiciona todo
        for (String nombreEnemigo : spawnsJson.keySet()) {
            
            // Extraer coordenadas directamente a tu propia clase Posicion
            String[] coordenadas = spawnsJson.getString(nombreEnemigo).split(",");
            int fila = Integer.parseInt(coordenadas[0].trim());
            int columna = Integer.parseInt(coordenadas[1].trim());
            Posicion pos = new Posicion(fila, columna);
            
            Supplier<Vek> constructor = FABRICA_VEKS.get(nombreEnemigo);

            Vek nuevoVek = constructor.get();
            tablero.posicionarUnidad(pos, nuevoVek);
        }
    }
}