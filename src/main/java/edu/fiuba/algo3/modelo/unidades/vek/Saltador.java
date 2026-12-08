package edu.fiuba.algo3.modelo.unidades.vek;
import edu.fiuba.algo3.modelo.armas.Golpe;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.TerrestreVek;


public class Saltador extends Vek {

    private static final int VIDA = 2;
    private static final int MOVIMIENTO = 3;
    private static final int DANIO_MORDIDA = 2;

    public Saltador() {
        super(VIDA, MOVIMIENTO, new Golpe(DANIO_MORDIDA), new TerrestreVek());
    }
    @Override public String nombre() { return "Saltador"; }
}
