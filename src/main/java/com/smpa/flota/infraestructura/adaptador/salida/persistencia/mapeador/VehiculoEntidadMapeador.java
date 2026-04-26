package com.smpa.flota.infraestructura.adaptador.salida.persistencia.mapeador;

import com.smpa.flota.dominio.modelo.DocumentoVehiculo;
import com.smpa.flota.dominio.modelo.FotoVehiculo;
import com.smpa.flota.dominio.modelo.Vehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad.DocumentoVehiculoEntidad;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad.FotoVehiculoEntidad;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad.VehiculoEntidad;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class VehiculoEntidadMapeador {

    // ─── Dominio → Entidad ────────────────────────────────────────────────────

    public VehiculoEntidad aEntidad(Vehiculo vehiculo) {
        VehiculoEntidad entidad = new VehiculoEntidad();

        entidad.setId(vehiculo.getId());
        entidad.setPlaca(vehiculo.getPlaca());
        entidad.setMarca(vehiculo.getMarca());
        entidad.setModelo(vehiculo.getModelo());
        entidad.setAnio(vehiculo.getAnio());
        entidad.setColor(vehiculo.getColor());
        entidad.setNumeroMotor(vehiculo.getNumeroMotor());
        entidad.setNumeroChassis(vehiculo.getNumeroChassis());
        entidad.setTipoCombustible(vehiculo.getTipoCombustible());
        entidad.setCapacidadPasajeros(vehiculo.getCapacidadPasajeros());
        entidad.setTipoServicio(vehiculo.getTipoServicio());
        entidad.setEstado(vehiculo.getEstado());
        entidad.setFechaRegistro(vehiculo.getFechaRegistro());
        entidad.setFechaActualizacion(vehiculo.getFechaActualizacion());

        return entidad;
    }

    // ─── Entidad → Dominio ────────────────────────────────────────────────────

    public Vehiculo aDominio(VehiculoEntidad entidad) {
        Vehiculo vehiculo = new Vehiculo();

        vehiculo.setId(entidad.getId());
        vehiculo.setPlaca(entidad.getPlaca());
        vehiculo.setMarca(entidad.getMarca());
        vehiculo.setModelo(entidad.getModelo());
        vehiculo.setAnio(entidad.getAnio());
        vehiculo.setColor(entidad.getColor());
        vehiculo.setNumeroMotor(entidad.getNumeroMotor());
        vehiculo.setNumeroChassis(entidad.getNumeroChassis());
        vehiculo.setTipoCombustible(entidad.getTipoCombustible());
        vehiculo.setCapacidadPasajeros(entidad.getCapacidadPasajeros());
        vehiculo.setTipoServicio(entidad.getTipoServicio());
        vehiculo.setEstado(entidad.getEstado());
        vehiculo.setFechaRegistro(entidad.getFechaRegistro());
        vehiculo.setFechaActualizacion(entidad.getFechaActualizacion());

        // Mapear documentos si están cargados
        if (entidad.getDocumentos() != null) {
            List<DocumentoVehiculo> documentos = entidad.getDocumentos()
                    .stream()
                    .map(this::documentoADominio)
                    .collect(Collectors.toList());
            vehiculo.setDocumentos(documentos);
        } else {
            vehiculo.setDocumentos(Collections.emptyList());
        }

        // Mapear fotos si están cargadas
        if (entidad.getFotos() != null) {
            List<FotoVehiculo> fotos = entidad.getFotos()
                    .stream()
                    .map(this::fotoADominio)
                    .collect(Collectors.toList());
            vehiculo.setFotos(fotos);
        } else {
            vehiculo.setFotos(Collections.emptyList());
        }

        return vehiculo;
    }

    public DocumentoVehiculo documentoADominio(DocumentoVehiculoEntidad entidad) {
        DocumentoVehiculo documento = new DocumentoVehiculo();
        documento.setId(entidad.getId());
        documento.setVehiculoId(entidad.getVehiculo().getId());
        documento.setTipoDocumento(entidad.getTipoDocumento());
        documento.setNombreArchivo(entidad.getNombreArchivo());
        documento.setRutaArchivo(entidad.getRutaArchivo());
        documento.setTamanoBytes(entidad.getTamanoBytes());
        documento.setFechaVencimiento(entidad.getFechaVencimiento());
        documento.setFechaCarga(entidad.getFechaCarga());
        return documento;
    }

    public DocumentoVehiculoEntidad documentoAEntidad(DocumentoVehiculo documento,
                                                       VehiculoEntidad vehiculoEntidad) {
        DocumentoVehiculoEntidad entidad = new DocumentoVehiculoEntidad();
        entidad.setVehiculo(vehiculoEntidad);
        entidad.setTipoDocumento(documento.getTipoDocumento());
        entidad.setNombreArchivo(documento.getNombreArchivo());
        entidad.setRutaArchivo(documento.getRutaArchivo());
        entidad.setTamanoBytes(documento.getTamanoBytes());
        entidad.setFechaVencimiento(documento.getFechaVencimiento());
        return entidad;
    }

    public FotoVehiculo fotoADominio(FotoVehiculoEntidad entidad) {
        FotoVehiculo foto = new FotoVehiculo();
        foto.setId(entidad.getId());
        foto.setVehiculoId(entidad.getVehiculo().getId());
        foto.setNombreArchivo(entidad.getNombreArchivo());
        foto.setRutaArchivo(entidad.getRutaArchivo());
        foto.setPosicion(entidad.getPosicion());
        foto.setTamanoBytes(entidad.getTamanoBytes());
        foto.setFechaCarga(entidad.getFechaCarga());
        return foto;
    }

    public FotoVehiculoEntidad fotoAEntidad(FotoVehiculo foto,
                                             VehiculoEntidad vehiculoEntidad) {
        FotoVehiculoEntidad entidad = new FotoVehiculoEntidad();
        entidad.setVehiculo(vehiculoEntidad);
        entidad.setNombreArchivo(foto.getNombreArchivo());
        entidad.setRutaArchivo(foto.getRutaArchivo());
        entidad.setPosicion(foto.getPosicion());
        entidad.setTamanoBytes(foto.getTamanoBytes());
        return entidad;
    }

    /* private ColorVehiculo convertirStringAColorVehiculo(String colorStr) {
        if (colorStr == null) return null;
        for (ColorVehiculo color : ColorVehiculo.values()) {
            if (color.getDescripcion().equalsIgnoreCase(colorStr)) {
                return color;
            }
        }
        return null;
    } */
}