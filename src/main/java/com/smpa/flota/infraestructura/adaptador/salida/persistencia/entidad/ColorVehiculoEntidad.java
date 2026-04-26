package com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad;

import jakarta.persistence.*;

@Entity
@Table(name = "colores_vehiculo")
public class ColorVehiculoEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(name = "activo", nullable = false)
    private boolean activo = true;

    public ColorVehiculoEntidad() {}

    public ColorVehiculoEntidad(String nombre) {
        this.nombre = nombre;
        this.activo = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}