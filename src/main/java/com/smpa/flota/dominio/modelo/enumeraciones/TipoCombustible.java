package com.smpa.flota.dominio.modelo.enumeraciones;

public enum TipoCombustible {
    GASOLINA("Gasolina"),
    DIESEL("Diésel"),
    GAS_NATURAL("Gas Natural"),
    ELECTRICO("Eléctrico"),
    HIBRIDO("Híbrido gasolina y gas");

    private final String descripcion;

    TipoCombustible(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}