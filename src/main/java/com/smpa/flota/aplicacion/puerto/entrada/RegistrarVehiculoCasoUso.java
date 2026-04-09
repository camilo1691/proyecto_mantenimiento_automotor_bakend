package com.smpa.flota.aplicacion.puerto.entrada;

import com.smpa.flota.dominio.modelo.Vehiculo;
import com.smpa.flota.infraestructura.adaptador.entrada.rest.dto.RegistrarVehiculoSolicitud;

public interface RegistrarVehiculoCasoUso {

    /**
     * Registra un nuevo vehículo en el sistema.
     * Aplica las reglas de negocio de la HUF-001:
     * - Valida duplicados de placa, chasis y motor
     * - Determina el estado según documentos adjuntos y su vigencia
     * - Almacena documentos y fotos vinculados al vehículo
     *
     * @param solicitud DTO con los datos del vehículo y documentos
     * @return Vehiculo registrado con su estado asignado
     */
    Vehiculo registrar(RegistrarVehiculoSolicitud solicitud);
}