package com.smpa.flota.dominio.excepcion;

public class PlacaDuplicadaExcepcion extends RuntimeException {

    private final String placa;

    public PlacaDuplicadaExcepcion(String placa) {
        super("La placa " + placa + " ya está registrada");
        this.placa = placa;
    }

    public String getPlaca() { return placa; }
}