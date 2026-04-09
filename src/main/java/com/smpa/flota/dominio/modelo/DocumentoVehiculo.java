package com.smpa.flota.dominio.modelo;

import com.smpa.flota.dominio.modelo.enumeraciones.TipoDocumento;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class DocumentoVehiculo {

    private Long id;
    private Long vehiculoId;
    private TipoDocumento tipoDocumento;
    private String nombreArchivo;
    private String rutaArchivo;
    private Long tamanoBytes;
    private LocalDate fechaVencimiento;
    private LocalDateTime fechaCarga;

    public DocumentoVehiculo() {}

    public DocumentoVehiculo(Long vehiculoId, TipoDocumento tipoDocumento,
                              String nombreArchivo, String rutaArchivo,
                              Long tamanoBytes, LocalDate fechaVencimiento) {
        this.vehiculoId = vehiculoId;
        this.tipoDocumento = tipoDocumento;
        this.nombreArchivo = nombreArchivo;
        this.rutaArchivo = rutaArchivo;
        this.tamanoBytes = tamanoBytes;
        this.fechaVencimiento = fechaVencimiento;
        this.fechaCarga = LocalDateTime.now();
    }

    public boolean estaVencido() {
        if (fechaVencimiento == null) return false;
        return fechaVencimiento.isBefore(LocalDate.now());
    }

    // ─── Getters y Setters ───────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }

    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(TipoDocumento tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

    public String getRutaArchivo() { return rutaArchivo; }
    public void setRutaArchivo(String rutaArchivo) { this.rutaArchivo = rutaArchivo; }

    public Long getTamanoBytes() { return tamanoBytes; }
    public void setTamanoBytes(Long tamanoBytes) { this.tamanoBytes = tamanoBytes; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public LocalDateTime getFechaCarga() { return fechaCarga; }
    public void setFechaCarga(LocalDateTime fechaCarga) { this.fechaCarga = fechaCarga; }
}