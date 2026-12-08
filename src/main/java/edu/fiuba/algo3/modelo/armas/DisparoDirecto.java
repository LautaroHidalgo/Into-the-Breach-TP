package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public abstract class DisparoDirecto extends Arma {

    protected DisparoDirecto(int danio) {
        super(danio);
    }

    @Override
    public boolean alcanza(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!origen.estaAlineadaCon(objetivo) || !tablero.estaDentro(objetivo)) {
            return false;
        }

        Direccion direccion = origen.direccionHacia(objetivo);
        Posicion impacto = tablero.buscarPrimerImpacto(origen, direccion);

        return impacto.equals(objetivo) || !tablero.estaDentro(impacto);
    }

    @Override
    public Posicion posicionImpacto(Tablero tablero, Posicion origen, Direccion direccion) {
        return tablero.buscarPrimerImpacto(origen, direccion);
    }

    @Override
    protected final void disparar(Tablero tablero, Posicion origen, Posicion objetivo) {
        Direccion direccion = origen.direccionHacia(objetivo);
        tablero.atacar(objetivo, danio);
        aplicarEfectoSobre(tablero, objetivo, direccion);
    }

    protected abstract void aplicarEfectoSobre(Tablero tablero, Posicion posicion, Direccion direccion);

    @Override
    public boolean alcanceDesdePosicionHipotetica(Tablero tablero, Posicion posicionActual, Posicion origenHipotetico, Posicion objetivo) {
        if (!origenHipotetico.estaAlineadaCon(objetivo) || !tablero.estaDentro(objetivo)) {
            return false;
        }

        Direccion direccion = origenHipotetico.direccionHacia(objetivo);
        Posicion impacto = tablero.buscarPrimerImpactoDesdePosicionHipotetica(posicionActual, origenHipotetico, direccion);

        return impacto.equals(objetivo) || !tablero.estaDentro(impacto);
    }
}