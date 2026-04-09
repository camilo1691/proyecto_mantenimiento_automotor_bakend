package com.smpa.flota.dominio.modelo;

import java.time.LocalDateTime;

public class FotoVehiculo {

    private Long id;
    private Long vehiculoId;
    private String nombreArchivo;
    private String rutaArchivo;
    private String posicion; // frontal, izquierda, derecha, trasera
    private Long tamanoBytes;
    private LocalDateTime fechaCarga;

    public FotoVehiculo() {}

    public FotoVehiculo(Long vehiculoId, String nombreArchivo,
                        String rutaArchivo, String posicion, Long tamanoBytes) {
        this.vehiculoId = vehiculoId;
        this.nombreArchivo = nombreArchivo;
        this.rutaArchivo = rutaArchivo;
        this.posicion = posicion;
        this.tamanoBytes = tamanoBytes;
        this.fechaCarga = LocalDateTime.now();
    }

    // ─── Getters y Setters ───────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

    public String getRutaArchivo() { return rutaArchivo; }
    public void setRutaArchivo(String rutaArchivo) { this.rutaArchivo = rutaArchivo; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public Long getTamanoBytes() { return tamanoBytes; }
    public void setTamanoBytes(Long tamanoBytes) { this.tamanoBytes = tamanoBytes; }

    public LocalDateTime getFechaCarga() { return fechaCarga; }
    public void setFechaCarga(LocalDateTime fechaCarga) { this.fechaCarga = fechaCarga; }
}