package edu.fiuba.algo3.repositorios;

import edu.fiuba.algo3.modelo.casilla.RedElectrica;
import edu.fiuba.algo3.modelo.fases.GeneradorMechs;
import edu.fiuba.algo3.modelo.fases.GeneradorVeks;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.excepciones.TableroInvalidoException;
import edu.fiuba.algo3.modelo.unidades.mech.Mech;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CargadorPartidaJSON {

    private final GeneradorMechs generadorMechs = new GeneradorMechs();
    private final GeneradorVeks generadorVeks = new GeneradorVeks();

    public Partida cargar(String rutaMision) {
        try (FileReader archivo = new FileReader(rutaMision)) {
            JSONObject raiz = (JSONObject) new JSONParser().parse(archivo);

            String rutaMapa = (String) raiz.get("mapa");
            RedElectrica redElectrica = new RedElectrica();
            Tablero tablero = new Tablero(new File(rutaMapa), redElectrica);

            cargarMechs((JSONArray) raiz.get("mechs"), tablero);
            List<Vek> veksIniciales = cargarVeksIniciales((JSONArray) raiz.get("veksIniciales"), tablero);
            Map<Integer, Map<Posicion, String>> emergenciasPorTurno =
                    cargarEmergencias((JSONArray) raiz.get("emergencias"), tablero);

            return new Partida(tablero, redElectrica, veksIniciales, emergenciasPorTurno);
        } catch (IOException | ParseException | RuntimeException e) {
            throw new TableroInvalidoException("No se pudo cargar la misión: " + e.getMessage());
        }
    }

    private void cargarMechs(JSONArray datosMechs, Tablero tablero) {
        for (Object elemento : datosMechs) {
            JSONObject dato = (JSONObject) elemento;
            Mech mech = generadorMechs.generar((String) dato.get("tipo"));
            tablero.posicionarUnidad(leerPosicion(dato), mech);
        }
    }

    private List<Vek> cargarVeksIniciales(JSONArray datosVeks, Tablero tablero) {
        List<Vek> veks = new ArrayList<>();
        for (Object elemento : datosVeks) {
            JSONObject dato = (JSONObject) elemento;
            Vek vek = generadorVeks.generar((String) dato.get("tipo"));
            tablero.posicionarUnidad(leerPosicion(dato), vek);
            veks.add(vek);
        }
        return veks;
    }

    private Map<Integer, Map<Posicion, String>> cargarEmergencias(JSONArray datosEmergencias, Tablero tablero) {
        Map<Integer, Map<Posicion, String>> porTurno = new LinkedHashMap<>();
        for (Object elemento : datosEmergencias) {
            JSONObject dato = (JSONObject) elemento;
            int turno = ((Number) dato.get("turno")).intValue();
            String tipo = (String) dato.get("tipo");
            generadorVeks.generar(tipo);
            Posicion posicion = leerPosicion(dato);
            tablero.verificarCasillaValidaParaEmergencia(posicion);

            porTurno.computeIfAbsent(turno, k -> new LinkedHashMap<>()).put(posicion, tipo);
        }
        return porTurno;
    }

    private Posicion leerPosicion(JSONObject dato) {
        int fila = ((Number) dato.get("fila")).intValue();
        int columna = ((Number) dato.get("columna")).intValue();
        return new Posicion(fila, columna);
    }

    private static final String RUTA_MISION_PREDEFINIDA = "src/main/mapas/misionInicial.json";

    public Partida cargarMisionPredefinida() {
        return cargar(RUTA_MISION_PREDEFINIDA);
    }
}