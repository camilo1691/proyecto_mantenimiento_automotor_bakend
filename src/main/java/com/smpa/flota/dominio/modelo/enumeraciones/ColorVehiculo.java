package com.smpa.flota.dominio.modelo.enumeraciones;

public enum ColorVehiculo {
    BLANCO("Blanco"),
    NEGRO("Negro"),
    GRIS("Gris"),
    PLATEADO("Plateado"),
    ROJO("Rojo"),
    AZUL("Azul"),
    VERDE("Verde"),
    AMARILLO("Amarillo"),
    NARANJA("Naranja"),
    MARRON("Marrón"),
    BEIGE("Beige"),
    DORADO("Dorado"),
    BORDO("Bordó"),
    CELESTE("Celeste"),
    VERDE_OSCURO("Verde oscuro"),
    AZUL_MARINO("Azul marino"),
    GRIS_OSCURO("Gris oscuro"),
    ROJO_OSCURO("Rojo oscuro"),
    VIOLETA("Violeta"),
    ROSA("Rosa"),
    TURQUESA("Turquesa"),
    TERRACOTA("Terracota");

    private final String descripcion;

    ColorVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    
}