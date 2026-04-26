package com.smpa.flota.infraestructura.adaptador.entrada.rest;

import com.smpa.flota.aplicacion.puerto.entrada.RegistrarVehiculoCasoUso;
import com.smpa.flota.dominio.modelo.Vehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.MarcaVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoCombustible;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoServicio;
//import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.infraestructura.adaptador.entrada.rest.dto.RegistrarVehiculoSolicitud;
import com.smpa.flota.infraestructura.adaptador.entrada.rest.dto.VehiculoRespuesta;
import com.smpa.flota.infraestructura.adaptador.entrada.rest.mapeador.VehiculoMapeador;
import com.smpa.compartido.respuesta.RespuestaApi;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.jboss.resteasy.reactive.multipart.FileUpload;
import org.jboss.resteasy.reactive.RestForm;
import java.util.Arrays;

import java.io.FileInputStream;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Path("/api/v1/vehiculos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.MULTIPART_FORM_DATA)
@Tag(name = "Vehículos", description = "Gestión de vehículos de la flota")
public class VehiculoRecurso {

    @Inject
    RegistrarVehiculoCasoUso registrarVehiculoCasoUso;

    @Inject
    VehiculoMapeador vehiculoMapeador;

    // ======================================================
    // NUEVOS ENDPOINTS PARA LISTAS DESPLEGABLES
    // ======================================================
    
    @GET
    @Path("/marcas")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)  // Este GET no consume nada, pero se deja por consistencia
    @Operation(summary = "Listar todas las marcas de vehículos disponibles")
    public Response listarMarcas() {
        List<MarcaVehiculo> marcas = Arrays.asList(MarcaVehiculo.values());
        return Response.ok(marcas).build();
    }

    @GET
    @Path("/modelos-por-marca/{marca}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Obtener modelos disponibles por marca")
    public Response getModelosPorMarca(@PathParam("marca") MarcaVehiculo marca) {
        return Response.ok(marca.getModelos()).build();
    }

    @GET
    @Path("/tipos-combustible")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Listar todos los tipos de combustible disponibles")
    public Response listarTiposCombustible() {
        return Response.ok(Arrays.asList(TipoCombustible.values())).build();
    }

    @GET
    @Path("/tipos-servicio")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Listar todos los tipos de servicio disponibles")
    public Response listarTiposServicio() {
        return Response.ok(Arrays.asList(TipoServicio.values())).build();
    }
    @GET
    @Path("/color-de-vehiculo")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Listar todos los colores disponibles")
    public Response listarColoresVehiculo() {
        return Response.ok(Arrays.asList(ColorVehiculo.values())).build();
    }


    // ─────────────────────────────────────────────────────────────────────────
    // POST /api/v1/vehiculos — Registrar vehículo
    // ─────────────────────────────────────────────────────────────────────────

    @POST
    @Operation(
        summary     = "Registrar un nuevo vehículo",
        description = "Registra un vehículo con sus datos obligatorios y documentos. " +
                      "Determina el estado según vigencia de documentos"
    )
    public Response registrarVehiculo(
            // ─── Datos del vehículo ───────────────────────────────────────
            @RestForm("Placa")
            @Schema(defaultValue = "ABC123")
            String placa,
            @RestForm("Marca") 
            @Schema(defaultValue = "Chevrolet")
            com.smpa.flota.dominio.modelo.enumeraciones.MarcaVehiculo marca,
            //String marca,
            @RestForm("Modelo")
            @Schema(defaultValue = "Aveo")
            String modelo,
            @RestForm("Año")
            @Schema(defaultValue = "2020")
            Integer anio,
            @RestForm("Color")
            @Schema(defaultValue = "Azul")
            com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo color,
            //String color,
            @RestForm("Numero Motor")
            @Schema(defaultValue = "MTR123456")
            String numeroMotor,
            @RestForm("Numero Chassis")
            @Schema(defaultValue = "CHS123456")
            String numeroChassis,
            @RestForm("Tipo Combustible")
            @Schema(defaultValue = "Gasolina")
            //String tipoCombustible,
            com.smpa.flota.dominio.modelo.enumeraciones.TipoCombustible tipoCombustible,
            @RestForm("Capacidad Pasajeros")
            @Schema(defaultValue = "5")
            Integer capacidadPasajeros,
            @RestForm("Tipo Servicio")
            @Schema (defaultValue = "Especial")
            com.smpa.flota.dominio.modelo.enumeraciones.TipoServicio tipoServicio,
            //String tipoServicio,
            @RestForm("Guardar Como PreRegistro")
            @Schema(defaultValue = "Si/No")
            boolean guardarComoPreRegistro,

            // ─── Fechas de vencimiento ────────────────────────────────────
            @RestForm("Fecha Vencimiento Soat")
            @Schema(description = "Ingrese la fecha de vencimiento del SOAT en formato AAAA-MM-DD", defaultValue = "2024-12-31")
            String fechaVencimientoSoat,
            @RestForm("Fecha Vencimiento Revision Tecnicomecanica")
            @Schema(description = "Ingrese la fecha de vencimiento de lA Revisión Tecnicomecanica en formato AAAA-MM-DD", defaultValue = "2024-12-31")
            String fechaVencimientoRevision,
            @RestForm("Fecha Vencimiento Seguro Contractual")
            @Schema(description = "Ingrese la fecha de vencimiento del Seguro Contractual en formato AAAA-MM-DD", defaultValue = "2024-12-31")
            String fechaVencimientoSeguroContractual,
            @RestForm("Fecha Vencimiento Seguro Extra contractual")
            @Schema(description = "Ingrese la fecha de vencimiento del Seguro Extra contractual en formato AAAA-MM-DD", defaultValue = "2024-12-31")
            String fechaVencimientoSeguroExtracontractual,

            // ─── Archivos adjuntos ────────────────────────────────────────
            @RestForm("Tarjeta Propiedad")
            @Schema(description = "Ingrese la tarjeta de propiedad del vehículo")
            FileUpload tarjetaPropiedad,
            @RestForm("Soat")
            @Schema(description = "Ingrese el SOAT del vehículo")
            FileUpload soat,
            @RestForm("Revision TecnicoMecanica")
            @Schema(description = "Ingrese la revisión técnica del vehículo")
            FileUpload revisionTecnicoMecanica,
            @RestForm("Seguro Contractual")
            @Schema(description = "Ingrese el seguro contractual del vehículo")
            FileUpload seguroContractual,
            @RestForm("Seguro Extracontractual")
            @Schema(description = "Ingrese el seguro extracontractual del vehículo")
            FileUpload seguroExtracontractual,
            @RestForm("Tarjeta Operacion")
            @Schema(description = "Ingrese la tarjeta de operación del vehículo")
            FileUpload tarjetaOperacion,
            @RestForm("Fotos")
            @Schema(description = "Ingrese las fotos del vehículo")
            List<FileUpload> fotos

    ) throws Exception {

        // ── Construir solicitud ───────────────────────────────────────────────
        RegistrarVehiculoSolicitud solicitud = new RegistrarVehiculoSolicitud();
        solicitud.setPlaca(placa);
        solicitud.setMarca(marca);
        solicitud.setModelo(modelo);
        solicitud.setAnio(anio);
        solicitud.setColor(color);
        solicitud.setNumeroMotor(numeroMotor);
        solicitud.setNumeroChassis(numeroChassis);
        //solicitud.setTipoCombustible(
        //        com.smpa.flota.dominio.modelo.enumeraciones.TipoCombustible.valueOf(tipoCombustible));
        solicitud.setTipoCombustible(tipoCombustible);
        solicitud.setCapacidadPasajeros(capacidadPasajeros);
        //solicitud.setTipoServicio(
                //com.smpa.flota.dominio.modelo.enumeraciones.TipoServicio.valueOf(tipoServicio));
        solicitud.setGuardarComoPreRegistro(guardarComoPreRegistro);

        // ── Mapear fechas de vencimiento ──────────────────────────────────────
        if (fechaVencimientoSoat != null)
            solicitud.setFechaVencimientoSoat(LocalDate.parse(fechaVencimientoSoat));
        if (fechaVencimientoRevision != null)
            solicitud.setFechaVencimientoRevision(LocalDate.parse(fechaVencimientoRevision));
        if (fechaVencimientoSeguroContractual != null)
            solicitud.setFechaVencimientoSeguroContractual(LocalDate.parse(fechaVencimientoSeguroContractual));
        if (fechaVencimientoSeguroExtracontractual != null)
            solicitud.setFechaVencimientoSeguroExtracontractual(LocalDate.parse(fechaVencimientoSeguroExtracontractual));

        // ── Mapear archivos adjuntos ──────────────────────────────────────────
        solicitud.setTarjetaPropiedad(mapearArchivo(tarjetaPropiedad));
        solicitud.setSoat(mapearArchivo(soat));
        solicitud.setRevisionTecnicoMecanica(mapearArchivo(revisionTecnicoMecanica));
        solicitud.setSeguroContractual(mapearArchivo(seguroContractual));
        solicitud.setSeguroExtracontractual(mapearArchivo(seguroExtracontractual));
        solicitud.setTarjetaOperacion(mapearArchivo(tarjetaOperacion));

        // ── Mapear fotos ──────────────────────────────────────────────────────
        if (fotos != null && !fotos.isEmpty()) {
            List<RegistrarVehiculoSolicitud.ArchivoAdjunto> fotosAdjuntas = new ArrayList<>();
            for (FileUpload foto : fotos) {
                fotosAdjuntas.add(mapearArchivo(foto));
            }
            solicitud.setFotos(fotosAdjuntas);
        }

        // ── Ejecutar caso de uso ──────────────────────────────────────────────
        Vehiculo vehiculoRegistrado = registrarVehiculoCasoUso.registrar(solicitud);
        VehiculoRespuesta respuesta = vehiculoMapeador.aDtoRespuesta(vehiculoRegistrado);

        return Response.status(Response.Status.CREATED)
                .entity(RespuestaApi.exito(respuesta, respuesta.getMensaje()))
                .build();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Método auxiliar para mapear FileUpload → ArchivoAdjunto
    // ─────────────────────────────────────────────────────────────────────────

    private RegistrarVehiculoSolicitud.ArchivoAdjunto mapearArchivo(FileUpload fileUpload)
            throws Exception {
        if (fileUpload == null || fileUpload.filePath() == null) return null;

        InputStream inputStream = new FileInputStream(fileUpload.filePath().toFile());

        return new RegistrarVehiculoSolicitud.ArchivoAdjunto(
                fileUpload.fileName(),
                inputStream,
                fileUpload.filePath().toFile().length(),
                fileUpload.contentType()
        );
    }
}
