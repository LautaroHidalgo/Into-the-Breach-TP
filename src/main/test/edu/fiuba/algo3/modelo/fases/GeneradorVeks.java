package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.unidades.vek.*;

import java.util.Map;
import java.util.function.Supplier;

public class GeneradorVeks {

    private static final Map<String, Supplier<Vek>> FABRICA_VEKS = Map.of(
            "Avispon", Avispon::new,
            "Luciernaga", Luciernaga::new,
            "Saltador", Saltador::new);

    public Vek generar(String tipo) {
        Supplier<Vek> constructor = FABRICA_VEKS.get(tipo);
        
        return constructor.get();
    }
}