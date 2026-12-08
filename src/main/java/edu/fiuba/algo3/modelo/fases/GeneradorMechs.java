package edu.fiuba.algo3.modelo.fases;

import edu.fiuba.algo3.modelo.unidades.mech.*;

import java.util.Map;
import java.util.function.Supplier;

public class GeneradorMechs {

    private static final Map<String, Supplier<Mech>> FABRICA_MECHS = Map.of(
            "MechCombate", MechCombate::new,
            "MechCanon", MechCanon::new,
            "MechArtilleria", MechArtilleria::new
    );

    public Mech generar(String tipo) {
        Supplier<Mech> constructor = FABRICA_MECHS.get(tipo);
        if (constructor == null) {
            throw new IllegalArgumentException("Tipo de Mech desconocido: " + tipo);
        }
        return constructor.get();
    }
}