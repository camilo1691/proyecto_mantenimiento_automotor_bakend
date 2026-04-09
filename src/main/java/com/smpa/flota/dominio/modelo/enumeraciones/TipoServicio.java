package com.smpa.flota.dominio.modelo.enumeraciones;

public enum TipoServicio {
    INDIVIDUAL("Individual"),
    COLECTIVO("Colectivo"),
    ESPECIAL("Especial"),
    ESCOLAR("Escolar");

    private final String descripcion;

    TipoServicio(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}