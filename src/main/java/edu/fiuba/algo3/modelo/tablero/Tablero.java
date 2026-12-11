package edu.fiuba.algo3.modelo.tablero;

import java.io.File;
import java.io.Reader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Collections;

import edu.fiuba.algo3.modelo.tablero.excepciones.*;
import edu.fiuba.algo3.modelo.unidades.*;
import edu.fiuba.algo3.modelo.unidades.vek.Vek;
import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.casilla.terrenos.FueraDelTablero;
import edu.fiuba.algo3.modelo.tablero.comandos.Comando;

public class Tablero {
    private Map<Posicion, Casilla> casillas = new HashMap<>();
    private static final int CASILLAS_MAXIMAS = 64;
    private static final int TAMANIO = 8;

    public Tablero(File mapa, RedElectrica redElectrica) {
        this(new LectorTableroCSV().transformarArchivo(mapa, redElectrica));
    }

    public Tablero(Reader mapa, RedElectrica redElectrica) {
        this(new LectorTableroCSV().transformar(mapa, redElectrica));
    }

    private Tablero(List<Casilla> listaCasillas) {
        if (listaCasillas.size() != CASILLAS_MAXIMAS) {
            throw new TableroInvalidoException("El tablero debe contener exactamente 64 casillas");
        }

        for (int i = 0; i < TAMANIO; i++) {
            for (int j = 0; j < TAMANIO; j++) {
                agregarCasilla(new Posicion(i, j), listaCasillas.get((i * TAMANIO + j)));
            }
        }
    }

    public Tablero() {
        this.casillas = new HashMap<>();
    }

    public void agregarCasilla(Posicion posicion, Casilla casilla) {
        casillas.put(posicion, casilla);
    }

    public boolean esIgualA(Tablero otro) {
        if (casillas.size() != otro.casillas.size()) {
            return false;
        }
        for (Posicion posicion : casillas.keySet()) {
            Casilla miCasilla = casillas.get(posicion);
            Casilla suCasilla = otro.casillaEn(posicion);
            if (!suCasilla.esIgual(miCasilla)) {
                return false;
            }
        }
        return true;
    }

    public void posicionarUnidad(Posicion posicion, Unidad unidad) {
        if (!estaDentro(posicion)) {
            throw new PosicionFueraDelTableroException(posicion);
        }
        Casilla casilla = casillaEn(posicion);

        verificarUnidadNoPosicionada(unidad);
        
        if (!casilla.suUnidadPuedePosicionarseEn(unidad)) {
            throw new AccionNoPermitidaException(
                    "Posicionamiento invalido");
        }

        casilla.recibirUnidadQueLlega(unidad);
    }

    private Casilla casillaEn(Posicion posicion) {
        return casillas.getOrDefault(posicion, new Casilla(new FueraDelTablero()));
    }

    public void verificarQueSePuedeAtacarDesde(Posicion origen) {
        if (!casillaEn(origen).suUnidadPuedeAtacar()) {
            throw new AccionNoPermitidaException("La unidad no puede atacar desde " + origen);
        }
    }

    public void verificarQueHayMechEn(Posicion origen) {
        casillaEn(origen).verificarUnidadControlablePorJugador();
    }

    public void contaminar(Posicion posicion) {
        casillaEn(posicion).contaminarUnidad();
    }

    public boolean estaDentro(Posicion posicion) {
        return casillas.containsKey(posicion);
    }

    public void atacar(Posicion posicion, int danio) {
        casillaEn(posicion).recibirAtaque(danio);
    }

    public void empujarUnidad(Posicion origen, Direccion direccion) {
        casillaEn(origen).empujarUnidadHacia(casillaEn(origen.obtenerAdyacente(direccion)));
    }

    public Posicion buscarPrimerImpacto(Posicion origen, Direccion direccion) {
        Posicion actual = origen.obtenerAdyacente(direccion);
        while (!casillaEn(actual).detieneDisparos()) {
            actual = actual.obtenerAdyacente(direccion);
        }
        return actual;
    }

    public Posicion buscarPrimerImpactoDesdePosicionHipotetica(Posicion posicionActual, Posicion origenHipotetico, Direccion direccion) {
        Posicion actual = origenHipotetico.obtenerAdyacente(direccion);
        while (actual.equals(posicionActual) || !casillaEn(actual).detieneDisparos()) {
            actual = actual.obtenerAdyacente(direccion);
        }
        return actual;
    }

    public Posicion posicionDe(Unidad unidad) {
        for (Posicion posicion : casillas.keySet()) {
            if (casillaEn(posicion).contiene(unidad)) {
                return posicion;
            }
        }
        throw new UnidadFueraDelTableroException();
    }

    public void atacarDesde(Posicion origen, Posicion objetivo) {
        casillaEn(origen).suUnidadAtaca(origen, objetivo, this);
    }

    public boolean unidadEstaEn(Unidad unidad, Posicion posicion) {
        return casillaEn(posicion).contiene(unidad);
    }

    public List<Posicion> movimientosValidosDesde(Posicion origen) {
        
        Casilla casillaOrigen = casillaEn(origen);
        
        if (!casillaOrigen.ocupada()) {
            throw new IllegalArgumentException("No hay unidad en el origen");
        }
        
        List<Posicion> movimientosValidos = new ArrayList<>();
        Queue<Posicion> pendientes = new ArrayDeque<>();
        Map<Posicion, Integer> distancias = new HashMap<>();
        
        pendientes.add(origen);
        distancias.put(origen, 0);

        while (!pendientes.isEmpty()) {
            Posicion actual = pendientes.remove();
            int distancia = distancias.get(actual);
        
            if (!casillaOrigen.suUnidadPuedeRecorrer(distancia + 1)) {
                continue;
            }
            
            for (Direccion direccion : Direccion.values()) {
                Posicion siguientePosicion = actual.obtenerAdyacente(direccion);
                Casilla siguienteCasilla = casillaEn(siguientePosicion);

                if (distancias.containsKey(siguientePosicion) 
                    || !casillaOrigen.suUnidadPuedeEntrarEn(siguienteCasilla)) {
                    continue;
                }

                distancias.put(siguientePosicion, distancia + 1);
                pendientes.add(siguientePosicion);
                if (casillaOrigen.suUnidadPuedePosicionarseEn(siguienteCasilla)){
                    movimientosValidos.add(siguientePosicion);
                }
            }
        }

        return movimientosValidos;
    }

    public Comando moverUnidad(Posicion origen, Posicion destino) {
        if (!movimientosValidosDesde(origen).contains(destino)) {
            throw new MovimientoNoPermitidoException("La unidad no puede moverse a " + destino);
        }
        return casillaEn(origen).moverUnidadA(casillaEn(destino));
    }

    public boolean comandoCorrespondeA(Comando comando, Posicion posicionActual) {
        return comando.correspondeA(casillaEn(posicionActual));
    }

    public void deshacerCon(Comando comando, Posicion posicionActual) {
        comando.deshacer(casillaEn(posicionActual));
    }

    public void reiniciarTurnoDeUnidades() {
        for (Casilla casilla : casillas.values()) {
            casilla.reiniciarTurnoUnidad();
        }
    }

    public boolean estaOcupada(Posicion posicion) {
        return casillaEn(posicion).ocupada();
    }

    public void emergerUnidad(Posicion posicion, Vek vek) {
        if (!estaDentro(posicion)) {
            throw new PosicionFueraDelTableroException(posicion);
        }
        casillaEn(posicion).emergerUnidad(vek);
    }

    public List<Posicion> posicionesEdificios() {
        List<Posicion> posiciones = new ArrayList<>();

        for (Posicion posicion : casillas.keySet()) {
            if (casillaEn(posicion).tieneEdificioIntacto()) {
                posiciones.add(posicion);
            }
        }
        Collections.sort(posiciones);
        return posiciones;
    }

    public List<Posicion> posicionesMechs() {
        List<Posicion> posiciones = new ArrayList<>();

        for (Posicion posicion : casillas.keySet()) {
            casillaEn(posicion).agregarPosicionSiContieneMech(posicion, posiciones);
        }
        Collections.sort(posiciones);
        return posiciones;
    }

    private void verificarUnidadNoPosicionada(Unidad unidad) {
        if (casillas.values().stream()
                .anyMatch(casilla -> casilla.contiene(unidad))) {
            throw new AccionNoPermitidaException(
                    "La unidad ya se encuentra posicionada en el tablero");
        }
    }

    public String nombreTerrenoEn(Posicion posicion) {
        return casillaEn(posicion).nombreTerreno();
    }

    public String nombreUnidadEn(Posicion posicion) {
        return casillaEn(posicion).nombreUnidad();
    }

    public int vidaUnidadEn(Posicion posicion) {
        return casillaEn(posicion).vidaUnidad();
    }

    public boolean unidadContaminadaEn(Posicion posicion) {
        return casillaEn(posicion).tieneUnidadContaminada();
    }

    public boolean unidadPuedeMoverseEn(Posicion posicion) {
        return casillaEn(posicion).suUnidadPuedeMoverseEnTurno();
    }

    public boolean unidadPuedeAtacarEn(Posicion posicion) {
        return casillaEn(posicion).suUnidadPuedeAtacarEnTurno();
    }

    public List<Posicion> objetivosValidosDesde(Posicion origen) {
        Casilla casillaOrigen = casillaEn(origen);
        List<Posicion> objetivos = new ArrayList<>();
        for (Posicion candidato : casillas.keySet()) {
            if (casillaOrigen.suUnidadAlcanzaObjetivo(this, origen, candidato)) {
                objetivos.add(candidato);
            }
        }
        Collections.sort(objetivos);
        return objetivos;
    }

    public void verificarCasillaValidaParaEmergencia(Posicion posicion) {
        if (!estaDentro(posicion) || !casillaEn(posicion).permiteEmergencia()) {
            throw new TableroInvalidoException("Casilla inválida para emergencia: " + posicion);
        }
    }
}