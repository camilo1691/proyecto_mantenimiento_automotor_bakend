package com.smpa.flota.dominio.modelo;

import com.smpa.flota.dominio.modelo.enumeraciones.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Vehiculo {

    private Long id;
    private String placa;
    private String marca;
    private String modelo;
    private Integer anio;
    private String color;
    private String numeroMotor;
    private String numeroChassis;
    private TipoCombustible tipoCombustible;
    private Integer capacidadPasajeros;
    private TipoServicio tipoServicio;
    private EstadoVehiculo estado;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaActualizacion;
    private List<DocumentoVehiculo> documentos = new ArrayList<>();
    private List<FotoVehiculo> fotos = new ArrayList<>();

    public Vehiculo() {}

    public Vehiculo(String placa, String marca, String modelo, Integer anio,
                    String color, String numeroMotor, String numeroChassis,
                    TipoCombustible tipoCombustible, Integer capacidadPasajeros,
                    TipoServicio tipoServicio) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.numeroMotor = numeroMotor;
        this.numeroChassis = numeroChassis;
        this.tipoCombustible = tipoCombustible;
        this.capacidadPasajeros = capacidadPasajeros;
        this.tipoServicio = tipoServicio;
        this.estado = EstadoVehiculo.PRE_REGISTRO;
        this.fechaRegistro = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }

    // ─── Getters y Setters ───────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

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

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public List<DocumentoVehiculo> getDocumentos() { return documentos; }
    public void setDocumentos(List<DocumentoVehiculo> documentos) { this.documentos = documentos; }

    public List<FotoVehiculo> getFotos() { return fotos; }
    public void setFotos(List<FotoVehiculo> fotos) { this.fotos = fotos; }
}