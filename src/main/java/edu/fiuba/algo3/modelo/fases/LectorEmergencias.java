package edu.fiuba.algo3.modelo.fases;

import java.util.Map;
import java.io.IOException;
import edu.fiuba.algo3.modelo.tablero.Posicion;

public interface LectorEmergencias {

    Map<Posicion, String> leer(String ruta) throws IOException;
}