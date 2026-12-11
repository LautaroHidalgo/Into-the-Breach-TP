package edu.fiuba.algo3.modelo.tablero.comandos;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.excepciones.MovimientoNoPermitidoException;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.estadosalud.EstadoSalud;

public class ComandoMover implements Comando {
    private final Unidad unidad;
    private final Casilla origen;
    private final Casilla destino;
    private final EstadoSalud estadoSaludPrevio;

    public ComandoMover(Unidad unidad, Casilla origen, Casilla destino, EstadoSalud estadoSaludPrevio) {
        this.unidad = unidad;
        this.origen = origen;
        this.destino = destino;
        this.estadoSaludPrevio = estadoSaludPrevio;
    }

    @Override
    public void ejecutar() {
        unidad.registrarMovimiento();
        origen.liberar();
        destino.recibirUnidadQueLlega(unidad);
    }

    @Override
    public void deshacer(Casilla casillaActual) {
        if (origen.ocupada()) {
            throw new MovimientoNoPermitidoException("No se puede deshacer: la casilla original está ocupada");
        }
        unidad.deshacerMovimiento(estadoSaludPrevio);
        casillaActual.liberar();
        origen.recibirUnidad(unidad);
    }

    @Override
    public boolean correspondeA(Casilla casilla) {
        return casilla.contiene(unidad);
    }

    @Override
    public boolean puedeDeshacerse() {
        return !origen.ocupada() && unidad.puedeDeshacerEnTurno();
    }
}