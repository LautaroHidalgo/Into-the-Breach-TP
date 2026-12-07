package edu.fiuba.algo3.modelo.tablero.excepciones;

public class UnidadFueraDelTableroException extends RuntimeException {
  public UnidadFueraDelTableroException() {
    super("La unidad no esta en el tablero");
  }
}
