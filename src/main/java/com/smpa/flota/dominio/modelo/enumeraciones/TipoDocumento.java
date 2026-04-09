package com.smpa.flota.dominio.modelo.enumeraciones;

public enum TipoDocumento {
    TARJETA_PROPIEDAD("Tarjeta de Propiedad", false),
    SOAT("SOAT", true),
    REVISION_TECNICO_MECANICA("Revisión Técnico-Mecánica", true),
    SEGURO_CONTRACTUAL("Seguro Contractual", true),
    SEGURO_EXTRACONTRACTUAL("Seguro Extracontractual", true),
    TARJETA_OPERACION("Tarjeta de Operación", true),
    FOTO_VEHICULO("Foto del Vehículo", false);

    private final String descripcion;
    private final boolean tieneVencimiento;

    TipoDocumento(String descripcion, boolean tieneVencimiento) {
        this.descripcion = descripcion;
        this.tieneVencimiento = tieneVencimiento;
    }

    public String getDescripcion() { return descripcion; }
    public boolean isTieneVencimiento() { return tieneVencimiento; }
}