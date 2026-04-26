package com.smpa.flota.infraestructura.adaptador.entrada.rest.dto;

import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.EstadoVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.MarcaVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoCombustible;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoServicio;
import java.time.LocalDateTime;
import java.util.List;

public class VehiculoRespuesta {

    private Long id;
    private String placa;
    private MarcaVehiculo marca;
    private String modelo;
    private Integer anio;
    private ColorVehiculo color;
    private String numeroMotor;
    private String numeroChassis;
    private TipoCombustible tipoCombustible;
    private Integer capacidadPasajeros;
    private TipoServicio tipoServicio;
    private EstadoVehiculo estado;
    private String descripcionEstado;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaActualizacion;
    private List<DocumentoVehiculoRespuesta> documentos;
    private List<FotoVehiculoRespuesta> fotos;
    private String mensaje;

    // ─── Clase interna DocumentoVehiculoRespuesta 
    public static class DocumentoVehiculoRespuesta {
        private Long id;
        private String tipoDocumento;
        private String nombreArchivo;
        private String fechaVencimiento;
        private boolean vencido;
        private String fechaCarga;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getTipoDocumento() { return tipoDocumento; }
        public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

        public String getNombreArchivo() { return nombreArchivo; }
        public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

        public String getFechaVencimiento() { return fechaVencimiento; }
        public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

        public boolean isVencido() { return vencido; }
        public void setVencido(boolean vencido) { this.vencido = vencido; }

        public String getFechaCarga() { return fechaCarga; }
        public void setFechaCarga(String fechaCarga) { this.fechaCarga = fechaCarga; }
    }

    // ─── Clase interna FotoVehiculoRespuesta 
    public static class FotoVehiculoRespuesta {
        private Long id;
        private String nombreArchivo;
        private String posicion;
        private String urlAcceso;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getNombreArchivo() { return nombreArchivo; }
        public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

        public String getPosicion() { return posicion; }
        public void setPosicion(String posicion) { this.posicion = posicion; }

        public String getUrlAcceso() { return urlAcceso; }
        public void setUrlAcceso(String urlAcceso) { this.urlAcceso = urlAcceso; }
    }

    // ─── Getters y Setters 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public MarcaVehiculo getMarca() { return marca; }
    public void setMarca(MarcaVehiculo marca) { this.marca = marca; }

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

    public EstadoVehiculo getEstado() { return estado; }
    public void setEstado(EstadoVehiculo estado) { this.estado = estado; }

    public String getDescripcionEstado() { return descripcionEstado; }
    public void setDescripcionEstado(String descripcionEstado) { this.descripcionEstado = descripcionEstado; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public List<DocumentoVehiculoRespuesta> getDocumentos() { return documentos; }
    public void setDocumentos(List<DocumentoVehiculoRespuesta> documentos) { this.documentos = documentos; }

    public List<FotoVehiculoRespuesta> getFotos() { return fotos; }
    public void setFotos(List<FotoVehiculoRespuesta> fotos) { this.fotos = fotos; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}