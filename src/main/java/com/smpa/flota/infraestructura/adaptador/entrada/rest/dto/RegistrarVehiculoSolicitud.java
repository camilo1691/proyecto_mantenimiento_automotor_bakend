package com.smpa.flota.infraestructura.adaptador.entrada.rest.dto;

import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.MarcaVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoCombustible;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoServicio;
import jakarta.validation.constraints.*;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.List;

public class RegistrarVehiculoSolicitud {

    // ─── Datos obligatorios del vehículo ─────────────────────────────────────

    @NotBlank(message = "La placa es obligatoria")
    @Pattern(regexp = "^[A-Z]{3}-?[0-9]{3}$", message = "Formato de placa inválido. Ejemplo: ABC-123")
    private String placa;

    @NotBlank(message = "La marca es obligatoria")
    private MarcaVehiculo marca;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @NotNull(message = "El año es obligatorio")
    @Min(value = 1990, message = "El año mínimo permitido es 1990")
    @Max(value = 2026, message = "El año no puede ser mayor a 2026")
    private Integer anio;

    @NotBlank(message = "El color es obligatorio")
    private ColorVehiculo color;

    @NotBlank(message = "El número de motor es obligatorio")
    private String numeroMotor;

    @NotBlank(message = "El número de chasis es obligatorio")
    private String numeroChassis;

    @NotNull(message = "El tipo de combustible es obligatorio")
    private TipoCombustible tipoCombustible;

    @NotNull(message = "La capacidad de pasajeros es obligatoria")
    @Min(value = 1, message = "La capacidad mínima es 1 pasajero")
    @Max(value = 100, message = "La capacidad máxima es 100 pasajeros")
    private Integer capacidadPasajeros;

    @NotNull(message = "El tipo de servicio es obligatorio")
    private TipoServicio tipoServicio;

    // ─── Indicador de guardado ────────────────────────────────────────────────

    private boolean guardarComoPreRegistro = false;

    // ─── Documentos adjuntos ──────────────────────────────────────────────────

    private ArchivoAdjunto tarjetaPropiedad;
    private ArchivoAdjunto soat;
    private LocalDate fechaVencimientoSoat;
    private ArchivoAdjunto revisionTecnicoMecanica;
    private LocalDate fechaVencimientoRevision;
    private ArchivoAdjunto seguroContractual;
    private LocalDate fechaVencimientoSeguroContractual;
    private ArchivoAdjunto seguroExtracontractual;
    private LocalDate fechaVencimientoSeguroExtracontractual;
    private ArchivoAdjunto tarjetaOperacion;

    // ─── Fotos del vehículo ───────────────────────────────────────────────────

    private List<ArchivoAdjunto> fotos;

    // ─── Clase interna para archivos adjuntos ─────────────────────────────────

    public static class ArchivoAdjunto {

        private String nombreArchivo;
        private InputStream contenido;
        private Long tamanoBytes;
        private String tipoMime;

        public ArchivoAdjunto() {}

        public ArchivoAdjunto(String nombreArchivo, InputStream contenido,
                               Long tamanoBytes, String tipoMime) {
            this.nombreArchivo = nombreArchivo;
            this.contenido = contenido;
            this.tamanoBytes = tamanoBytes;
            this.tipoMime = tipoMime;
        }

        public String getNombreArchivo() { return nombreArchivo; }
        public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

        public InputStream getContenido() { return contenido; }
        public void setContenido(InputStream contenido) { this.contenido = contenido; }

        public Long getTamanoBytes() { return tamanoBytes; }
        public void setTamanoBytes(Long tamanoBytes) { this.tamanoBytes = tamanoBytes; }

        public String getTipoMime() { return tipoMime; }
        public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }
    }

    // ─── Getters y Setters ────────────────────────────────────────────────────

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    //public String getMarca() { return marca; }
    //public void setMarca(String marca) { this.marca = marca; }
    public void setMarca(MarcaVehiculo marca) {
    this.marca = marca;
    }

    public MarcaVehiculo getMarca() {
    return marca;
    }


    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public ColorVehiculo getColor() { return color; }
    public void setColor(ColorVehiculo color) { this.color = color; }

    public String getNumeroMotor() { return numeroMotor; }
    public void setNumeroMotor(String numeroMotor) { this.numeroMotor = numeroMotor; }

    public String getNumeroChassis() { return numeroChassis; }
    public void setNumeroChassis(String numeroChassis) { this.numeroChassis = numeroChassis; }

    public TipoCombustible getTipoCombustible() { return tipoCombustible; }
    public void setTipoCombustible(TipoCombustible tipoCombustible) { this.tipoCombustible = tipoCombustible; }

    public Integer getCapacidadPasajeros() { return capacidadPasajeros; }
    public void setCapacidadPasajeros(Integer capacidadPasajeros) { this.capacidadPasajeros = capacidadPasajeros; }

    public TipoServicio getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(TipoServicio tipoServicio) { this.tipoServicio = tipoServicio; }

    public boolean isGuardarComoPreRegistro() { return guardarComoPreRegistro; }
    public void setGuardarComoPreRegistro(boolean guardarComoPreRegistro) { this.guardarComoPreRegistro = guardarComoPreRegistro; }

    public ArchivoAdjunto getTarjetaPropiedad() { return tarjetaPropiedad; }
    public void setTarjetaPropiedad(ArchivoAdjunto tarjetaPropiedad) { this.tarjetaPropiedad = tarjetaPropiedad; }

    public ArchivoAdjunto getSoat() { return soat; }
    public void setSoat(ArchivoAdjunto soat) { this.soat = soat; }

    public LocalDate getFechaVencimientoSoat() { return fechaVencimientoSoat; }
    public void setFechaVencimientoSoat(LocalDate fechaVencimientoSoat) { this.fechaVencimientoSoat = fechaVencimientoSoat; }

    public ArchivoAdjunto getRevisionTecnicoMecanica() { return revisionTecnicoMecanica; }
    public void setRevisionTecnicoMecanica(ArchivoAdjunto revisionTecnicoMecanica) { this.revisionTecnicoMecanica = revisionTecnicoMecanica; }

    public LocalDate getFechaVencimientoRevision() { return fechaVencimientoRevision; }
    public void setFechaVencimientoRevision(LocalDate fechaVencimientoRevision) { this.fechaVencimientoRevision = fechaVencimientoRevision; }

    public ArchivoAdjunto getSeguroContractual() { return seguroContractual; }
    public void setSeguroContractual(ArchivoAdjunto seguroContractual) { this.seguroContractual = seguroContractual; }

    public LocalDate getFechaVencimientoSeguroContractual() { return fechaVencimientoSeguroContractual; }
    public void setFechaVencimientoSeguroContractual(LocalDate f) { this.fechaVencimientoSeguroContractual = f; }

    public ArchivoAdjunto getSeguroExtracontractual() { return seguroExtracontractual; }
    public void setSeguroExtracontractual(ArchivoAdjunto seguroExtracontractual) { this.seguroExtracontractual = seguroExtracontractual; }

    public LocalDate getFechaVencimientoSeguroExtracontractual() { return fechaVencimientoSeguroExtracontractual; }
    public void setFechaVencimientoSeguroExtracontractual(LocalDate f) { this.fechaVencimientoSeguroExtracontractual = f; }

    public ArchivoAdjunto getTarjetaOperacion() { return tarjetaOperacion; }
    public void setTarjetaOperacion(ArchivoAdjunto tarjetaOperacion) { this.tarjetaOperacion = tarjetaOperacion; }

    public List<ArchivoAdjunto> getFotos() { return fotos; }
    public void setFotos(List<ArchivoAdjunto> fotos) { this.fotos = fotos; }
}