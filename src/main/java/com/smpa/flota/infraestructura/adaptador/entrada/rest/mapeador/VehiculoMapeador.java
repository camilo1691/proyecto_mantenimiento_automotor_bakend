package com.smpa.flota.infraestructura.adaptador.entrada.rest.mapeador;

import com.smpa.flota.dominio.modelo.DocumentoVehiculo;
import com.smpa.flota.dominio.modelo.FotoVehiculo;
import com.smpa.flota.dominio.modelo.Vehiculo;
import com.smpa.flota.infraestructura.adaptador.entrada.rest.dto.VehiculoRespuesta;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class VehiculoMapeador {

    public VehiculoRespuesta aDtoRespuesta(Vehiculo vehiculo) {
        VehiculoRespuesta respuesta = new VehiculoRespuesta();

        respuesta.setId(vehiculo.getId());
        respuesta.setPlaca(vehiculo.getPlaca());
        respuesta.setMarca(vehiculo.getMarca());
        respuesta.setModelo(vehiculo.getModelo());
        respuesta.setAnio(vehiculo.getAnio());
        respuesta.setColor(vehiculo.getColor());
        respuesta.setNumeroMotor(vehiculo.getNumeroMotor());
        respuesta.setNumeroChassis(vehiculo.getNumeroChassis());
        respuesta.setTipoCombustible(vehiculo.getTipoCombustible());
        respuesta.setCapacidadPasajeros(vehiculo.getCapacidadPasajeros());
        respuesta.setTipoServicio(vehiculo.getTipoServicio());
        respuesta.setEstado(vehiculo.getEstado());
        respuesta.setDescripcionEstado(vehiculo.getEstado().getDescripcion());
        respuesta.setFechaRegistro(vehiculo.getFechaRegistro());
        respuesta.setFechaActualizacion(vehiculo.getFechaActualizacion());
        respuesta.setMensaje("Vehículo " + vehiculo.getPlaca() + " registrado exitosamente");

        // Mapear documentos
        if (vehiculo.getDocumentos() != null) {
            List<VehiculoRespuesta.DocumentoVehiculoRespuesta> documentosDto =
                    vehiculo.getDocumentos().stream()
                            .map(this::mapearDocumento)
                            .collect(Collectors.toList());
            respuesta.setDocumentos(documentosDto);
        }

        // Mapear fotos
        if (vehiculo.getFotos() != null) {
            List<VehiculoRespuesta.FotoVehiculoRespuesta> fotosDto =
                    vehiculo.getFotos().stream()
                            .map(this::mapearFoto)
                            .collect(Collectors.toList());
            respuesta.setFotos(fotosDto);
        }

        return respuesta;
    }

    private VehiculoRespuesta.DocumentoVehiculoRespuesta mapearDocumento(
            DocumentoVehiculo documento) {

        VehiculoRespuesta.DocumentoVehiculoRespuesta dto =
                new VehiculoRespuesta.DocumentoVehiculoRespuesta();

        dto.setId(documento.getId());
        dto.setTipoDocumento(documento.getTipoDocumento().getDescripcion());
        dto.setNombreArchivo(documento.getNombreArchivo());
        dto.setVencido(documento.estaVencido());

        if (documento.getFechaVencimiento() != null) {
            dto.setFechaVencimiento(documento.getFechaVencimiento().toString());
        }
        if (documento.getFechaCarga() != null) {
            dto.setFechaCarga(documento.getFechaCarga().toString());
        }

        return dto;
    }

    private VehiculoRespuesta.FotoVehiculoRespuesta mapearFoto(FotoVehiculo foto) {
        VehiculoRespuesta.FotoVehiculoRespuesta dto =
                new VehiculoRespuesta.FotoVehiculoRespuesta();

        dto.setId(foto.getId());
        dto.setNombreArchivo(foto.getNombreArchivo());
        dto.setPosicion(foto.getPosicion());
        dto.setUrlAcceso("/api/v1/vehiculos/fotos/" + foto.getId());

        return dto;
    }
}