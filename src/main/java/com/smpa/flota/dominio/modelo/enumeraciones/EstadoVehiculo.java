package com.smpa.flota.dominio.modelo.enumeraciones;

public enum EstadoVehiculo {
    ACTIVO("Activo"),
    INACTIVO("Inactivo"),
    PRE_REGISTRO("Pre-registro"),
    PRE_REGISTRO_DOCUMENTOS_PENDIENTES("Pre-registro - Documentos pendientes"),
    INACTIVO_SOAT_VENCIDO("Inactivo - SOAT vencido");

    private final String descripcion;

    EstadoVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}