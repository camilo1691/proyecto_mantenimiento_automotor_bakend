package com.smpa.flota.dominio.excepcion;

public class ChasisDuplicadoExcepcion extends RuntimeException {

    private final String numeroChassis;
    private final String placaExistente;

    public ChasisDuplicadoExcepcion(String numeroChassis, String placaExistente) {
        super("El número de chasis " + numeroChassis
                + " ya está registrado en vehículo placa " + placaExistente);
        this.numeroChassis = numeroChassis;
        this.placaExistente = placaExistente;
    }

    public String getNumeroChassis() { return numeroChassis; }
    public String getPlacaExistente() { return placaExistente; }
}