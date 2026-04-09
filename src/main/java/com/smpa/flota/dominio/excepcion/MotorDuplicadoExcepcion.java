package com.smpa.flota.dominio.excepcion;

public class MotorDuplicadoExcepcion extends RuntimeException {

    private final String numeroMotor;
    private final String placaExistente;

    public MotorDuplicadoExcepcion(String numeroMotor, String placaExistente) {
        super("El número de motor " + numeroMotor
                + " ya está registrado en vehículo placa " + placaExistente);
        this.numeroMotor = numeroMotor;
        this.placaExistente = placaExistente;
    }

    public String getNumeroMotor() { return numeroMotor; }
    public String getPlacaExistente() { return placaExistente; }
}