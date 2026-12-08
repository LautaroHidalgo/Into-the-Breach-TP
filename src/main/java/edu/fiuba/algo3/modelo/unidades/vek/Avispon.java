package edu.fiuba.algo3.modelo.unidades.vek;
import edu.fiuba.algo3.modelo.armas.Golpe;
import edu.fiuba.algo3.modelo.unidades.desplazamiento.Volador;


public class Avispon extends Vek {

    public static final int VIDA = 2;
    public static final int MOVIMIENTO = 4;
    public static final int DANIO_PICADURA = 1;

    public Avispon() {
        super(VIDA, MOVIMIENTO, new Golpe(DANIO_PICADURA), new Volador());
    }
    @Override public String nombre() { return "Avispon"; }

}
