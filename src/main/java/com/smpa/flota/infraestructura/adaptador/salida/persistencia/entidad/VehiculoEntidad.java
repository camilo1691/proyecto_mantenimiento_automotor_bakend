package com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad;

import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.EstadoVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.MarcaVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoCombustible;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoServicio;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "vehiculos",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_vehiculo_placa",         columnNames = "placa"),
        @UniqueConstraint(name = "uq_vehiculo_numero_motor",  columnNames = "numero_motor"),
        @UniqueConstraint(name = "uq_vehiculo_numero_chassis",columnNames = "numero_chassis")
    }
)
public class VehiculoEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "placa", nullable = false, length = 10)
    private String placa;

    @Column(name = "marca", nullable = false, length = 50)
    private MarcaVehiculo marca;

    @Column(name = "modelo", nullable = false, length = 50)
    private String modelo;

    @Column(name = "anio", nullable = false)
    private Integer anio;

    @Enumerated(EnumType.STRING)
    @Column(name = "color", nullable = false, length = 30)
    private ColorVehiculo color;

    @Column(name = "numero_motor", nullable = false, length = 50)
    private String numeroMotor;

    @Column(name = "numero_chassis", nullable = false, length = 50)
    private String numeroChassis;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_combustible", nullable = false, length = 20)
    private TipoCombustible tipoCombustible;

    @Column(name = "capacidad_pasajeros", nullable = false)
    private Integer capacidadPasajeros;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_servicio", nullable = false, length = 20)
    private TipoServicio tipoServicio;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 50)
    private EstadoVehiculo estado;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "fecha_actualizacion", nullable = false)
    private LocalDateTime fechaActualizacion;

    @OneToMany(
        mappedBy      = "vehiculo",
        cascade       = CascadeType.ALL,
        orphanRemoval = true,
        fetch         = FetchType.LAZY
    )
    private List<DocumentoVehiculoEntidad> documentos = new ArrayList<>();

    @OneToMany(
        mappedBy      = "vehiculo",
        cascade       = CascadeType.ALL,
        orphanRemoval = true,
        fetch         = FetchType.LAZY
    )
    private List<FotoVehiculoEntidad> fotos = new ArrayList<>();

    // ─── Hooks JPA ────────────────────────────────────────────────────────────

    @PrePersist
    public void antesDeGuardar() {
        this.fechaRegistro      = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    public void antesDeActualizar() {
        this.fechaActualizacion = LocalDateTime.now();
    }

    // ─── Getters y Setters ────────────────────────────────────────────────────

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

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public List<DocumentoVehiculoEntidad> getDocumentos() { return documentos; }
    public void setDocumentos(List<DocumentoVehiculoEntidad> documentos) { this.documentos = documentos; }

    public List<FotoVehiculoEntidad> getFotos() { return fotos; }
    public void setFotos(List<FotoVehiculoEntidad> fotos) { this.fotos = fotos; }
}