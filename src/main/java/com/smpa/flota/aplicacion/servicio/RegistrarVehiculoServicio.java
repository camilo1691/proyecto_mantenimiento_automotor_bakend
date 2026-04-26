package com.smpa.flota.aplicacion.servicio;

import com.smpa.flota.aplicacion.puerto.entrada.RegistrarVehiculoCasoUso;
import com.smpa.flota.aplicacion.puerto.salida.AlmacenamientoDocumentoPuerto;
import com.smpa.flota.aplicacion.puerto.salida.RepositorioVehiculoPuerto;
import com.smpa.flota.dominio.excepcion.ChasisDuplicadoExcepcion;
import com.smpa.flota.dominio.excepcion.MotorDuplicadoExcepcion;
import com.smpa.flota.dominio.excepcion.PlacaDuplicadaExcepcion;
import com.smpa.flota.dominio.modelo.DocumentoVehiculo;
import com.smpa.flota.dominio.modelo.FotoVehiculo;
import com.smpa.flota.dominio.modelo.Vehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.EstadoVehiculo;
import com.smpa.flota.dominio.modelo.enumeraciones.TipoDocumento;
//import com.smpa.flota.dominio.modelo.enumeraciones.ColorVehiculo;
import com.smpa.flota.infraestructura.adaptador.entrada.rest.dto.RegistrarVehiculoSolicitud;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class RegistrarVehiculoServicio implements RegistrarVehiculoCasoUso {

    private static final long TAMANO_MAXIMO_BYTES = 50L * 1024 * 1024; // 50MB
    private static final List<String> TIPOS_MIME_PDF = List.of("application/pdf");
    private static final List<String> TIPOS_MIME_IMAGEN = List.of(
            "image/jpeg", "image/png", "image/webp"
    );

    @Inject
    RepositorioVehiculoPuerto repositorioVehiculo;

    @Inject
    AlmacenamientoDocumentoPuerto almacenamientoDocumento;

    @Override
    @Transactional
    public Vehiculo registrar(RegistrarVehiculoSolicitud solicitud) {

        // ── 1. Validar duplicados 
        validarDuplicados(solicitud);

        // ── 2. Validar archivos adjuntos 
        validarArchivosAdjuntos(solicitud);

        // ── 3. Construir el objeto Vehiculo de dominio 
        Vehiculo vehiculo = construirVehiculo(solicitud);

        // ── 4. Determinar el estado del vehículo 
        EstadoVehiculo estado = determinarEstado(solicitud);
        vehiculo.setEstado(estado);

        // ── 5. Guardar el vehículo en base de datos 
        Vehiculo vehiculoGuardado = repositorioVehiculo.guardar(vehiculo);

        // ── 6. Procesar y guardar documentos 
        List<DocumentoVehiculo> documentos = procesarDocumentos(solicitud, vehiculoGuardado.getId());
        vehiculoGuardado.setDocumentos(documentos);

        // ── 7. Procesar y guardar fotos 
        List<FotoVehiculo> fotos = procesarFotos(solicitud, vehiculoGuardado.getId());
        vehiculoGuardado.setFotos(fotos);

        return vehiculoGuardado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // VALIDACIONES
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Escenario 2 y 3 — Valida que la placa, chasis y motor no estén duplicados.
     */
    private void validarDuplicados(RegistrarVehiculoSolicitud solicitud) {

        // Validar placa duplicada
        if (repositorioVehiculo.existePorPlaca(solicitud.getPlaca())) {
            throw new PlacaDuplicadaExcepcion(solicitud.getPlaca());
        }

        // Validar chasis duplicado
        Optional<Vehiculo> vehiculoConMismoChasis =
                repositorioVehiculo.buscarPorNumeroChassis(solicitud.getNumeroChassis());

        if (vehiculoConMismoChasis.isPresent()) {
            throw new ChasisDuplicadoExcepcion(
                    solicitud.getNumeroChassis(),
                    vehiculoConMismoChasis.get().getPlaca()
            );
        }

        // Validar motor duplicado
        Optional<Vehiculo> vehiculoConMismoMotor =
                repositorioVehiculo.buscarPorNumeroMotor(solicitud.getNumeroMotor());

        if (vehiculoConMismoMotor.isPresent()) {
            throw new MotorDuplicadoExcepcion(
                    solicitud.getNumeroMotor(),
                    vehiculoConMismoMotor.get().getPlaca()
            );
        }
    }

    /**
     * Escenario 6 — Valida tamaño y tipo MIME de cada archivo adjunto.
     */
    private void validarArchivosAdjuntos(RegistrarVehiculoSolicitud solicitud) {

        // Validar documentos PDF
        validarArchivoPdf(solicitud.getTarjetaPropiedad(), "Tarjeta de Propiedad");
        validarArchivoPdf(solicitud.getSoat(), "SOAT");
        validarArchivoPdf(solicitud.getRevisionTecnicoMecanica(), "Revisión Técnico-Mecánica");
        validarArchivoPdf(solicitud.getSeguroContractual(), "Seguro Contractual");
        validarArchivoPdf(solicitud.getSeguroExtracontractual(), "Seguro Extracontractual");
        validarArchivoPdf(solicitud.getTarjetaOperacion(), "Tarjeta de Operación");

        // Validar fotos
        if (solicitud.getFotos() != null) {
            for (RegistrarVehiculoSolicitud.ArchivoAdjunto foto : solicitud.getFotos()) {
                validarArchivoImagen(foto);
            }
        }
    }

    private void validarArchivoPdf(RegistrarVehiculoSolicitud.ArchivoAdjunto archivo,
                                    String nombreDocumento) {
        if (archivo == null) return;

        if (archivo.getTamanoBytes() > TAMANO_MAXIMO_BYTES) {
            throw new IllegalArgumentException(
                    "El archivo " + nombreDocumento + " supera el tamaño máximo de 50MB"
            );
        }

        if (!TIPOS_MIME_PDF.contains(archivo.getTipoMime())) {
            throw new IllegalArgumentException(
                    "El archivo " + nombreDocumento + " debe ser formato PDF"
            );
        }
    }

    private void validarArchivoImagen(RegistrarVehiculoSolicitud.ArchivoAdjunto foto) {
        if (foto == null) return;

        if (foto.getTamanoBytes() > TAMANO_MAXIMO_BYTES) {
            throw new IllegalArgumentException(
                    "La foto " + foto.getNombreArchivo() + " supera el tamaño máximo de 50MB"
            );
        }

        if (!TIPOS_MIME_IMAGEN.contains(foto.getTipoMime())) {
            throw new IllegalArgumentException(
                    "La foto " + foto.getNombreArchivo() + " debe ser formato JPG, PNG o WEBP"
            );
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // CONSTRUCCIÓN DEL VEHÍCULO
    // ─────────────────────────────────────────────────────────────────────────

    private Vehiculo construirVehiculo(RegistrarVehiculoSolicitud solicitud) {
        return new Vehiculo(
                solicitud.getPlaca().replace("-", "").toUpperCase(),
                solicitud.getMarca(),
                solicitud.getModelo(),
                solicitud.getAnio(),
                solicitud.getColor(),
                solicitud.getNumeroMotor(),
                solicitud.getNumeroChassis(),
                solicitud.getTipoCombustible(),
                solicitud.getCapacidadPasajeros(),
                solicitud.getTipoServicio()
        );
    }
    

    

    // ─────────────────────────────────────────────────────────────────────────
    // DETERMINACIÓN DE ESTADO — Escenarios 1, 4 y 5
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Determina el estado del vehículo según:
     * - Si el usuario eligió guardar como pre-registro
     * - Si faltan documentos obligatorios
     * - Si algún documento está vencido
     * - Si todos los documentos están completos y vigentes → ACTIVO
     */
    private EstadoVehiculo determinarEstado(RegistrarVehiculoSolicitud solicitud) {

        // Escenario 5 — SOAT vencido
        if (solicitud.getSoat() != null && solicitud.getFechaVencimientoSoat() != null) {
            if (solicitud.getFechaVencimientoSoat().isBefore(LocalDate.now())) {
                if (!solicitud.isGuardarComoPreRegistro()) {
                    throw new IllegalStateException(
                            "No se puede activar vehículo con SOAT vencido. " +
                            "Guarde como Pre-registro o actualice el SOAT"
                    );
                }
                return EstadoVehiculo.INACTIVO_SOAT_VENCIDO;
            }
        }

        // Escenario 5 — Revisión técnico-mecánica vencida
        if (solicitud.getRevisionTecnicoMecanica() != null
                && solicitud.getFechaVencimientoRevision() != null) {
            if (solicitud.getFechaVencimientoRevision().isBefore(LocalDate.now())) {
                if (!solicitud.isGuardarComoPreRegistro()) {
                    throw new IllegalStateException(
                            "No se puede activar vehículo con Revisión Técnico-Mecánica vencida. " +
                            "Guarde como Pre-registro o actualice el documento"
                    );
                }
                return EstadoVehiculo.INACTIVO;
            }
        }

        // Escenario 4 — Documentos obligatorios faltantes
        if (solicitud.isGuardarComoPreRegistro() || !tieneDocumentosCompletos(solicitud)) {
            return EstadoVehiculo.PRE_REGISTRO_DOCUMENTOS_PENDIENTES;
        }

        // Escenario 1 — Todos los documentos completos y vigentes
        return EstadoVehiculo.ACTIVO;
    }

    /**
     * Verifica que todos los documentos obligatorios estén adjuntos.
     */
    private boolean tieneDocumentosCompletos(RegistrarVehiculoSolicitud solicitud) {
        return solicitud.getTarjetaPropiedad() != null
                && solicitud.getSoat() != null
                && solicitud.getFechaVencimientoSoat() != null
                && solicitud.getRevisionTecnicoMecanica() != null
                && solicitud.getFechaVencimientoRevision() != null
                && solicitud.getSeguroContractual() != null
                && solicitud.getTarjetaOperacion() != null
                && solicitud.getFotos() != null
                && !solicitud.getFotos().isEmpty();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // PROCESAMIENTO DE DOCUMENTOS Y FOTOS
    // ─────────────────────────────────────────────────────────────────────────

    private List<DocumentoVehiculo> procesarDocumentos(RegistrarVehiculoSolicitud solicitud,
                                                        Long vehiculoId) {
        List<DocumentoVehiculo> documentos = new ArrayList<>();

        agregarDocumento(documentos, vehiculoId, solicitud.getTarjetaPropiedad(),
                TipoDocumento.TARJETA_PROPIEDAD, null);

        agregarDocumento(documentos, vehiculoId, solicitud.getSoat(),
                TipoDocumento.SOAT, solicitud.getFechaVencimientoSoat());

        agregarDocumento(documentos, vehiculoId, solicitud.getRevisionTecnicoMecanica(),
                TipoDocumento.REVISION_TECNICO_MECANICA, solicitud.getFechaVencimientoRevision());

        agregarDocumento(documentos, vehiculoId, solicitud.getSeguroContractual(),
                TipoDocumento.SEGURO_CONTRACTUAL, solicitud.getFechaVencimientoSeguroContractual());

        agregarDocumento(documentos, vehiculoId, solicitud.getSeguroExtracontractual(),
                TipoDocumento.SEGURO_EXTRACONTRACTUAL, solicitud.getFechaVencimientoSeguroExtracontractual());

        agregarDocumento(documentos, vehiculoId, solicitud.getTarjetaOperacion(),
                TipoDocumento.TARJETA_OPERACION, null);

        return documentos;
    }

    private void agregarDocumento(List<DocumentoVehiculo> documentos, Long vehiculoId,
                                   RegistrarVehiculoSolicitud.ArchivoAdjunto archivo,
                                   TipoDocumento tipoDocumento, LocalDate fechaVencimiento) {
        if (archivo == null) return;

        String ruta = almacenamientoDocumento.almacenar(
                archivo.getContenido(),
                archivo.getNombreArchivo(),
                "documentos/" + vehiculoId
        );

        documentos.add(new DocumentoVehiculo(
                vehiculoId,
                tipoDocumento,
                archivo.getNombreArchivo(),
                ruta,
                archivo.getTamanoBytes(),
                fechaVencimiento
        ));
    }

    private List<FotoVehiculo> procesarFotos(RegistrarVehiculoSolicitud solicitud,
                                              Long vehiculoId) {
        List<FotoVehiculo> fotos = new ArrayList<>();

        if (solicitud.getFotos() == null) return fotos;

        String[] posiciones = {"frontal", "izquierda", "derecha", "trasera"};

        for (int i = 0; i < solicitud.getFotos().size(); i++) {
            RegistrarVehiculoSolicitud.ArchivoAdjunto fotoAdjunta = solicitud.getFotos().get(i);
            String posicion = i < posiciones.length ? posiciones[i] : "adicional-" + (i + 1);

            String ruta = almacenamientoDocumento.almacenar(
                    fotoAdjunta.getContenido(),
                    fotoAdjunta.getNombreArchivo(),
                    "fotos/" + vehiculoId
            );

            fotos.add(new FotoVehiculo(
                    vehiculoId,
                    fotoAdjunta.getNombreArchivo(),
                    ruta,
                    posicion,
                    fotoAdjunta.getTamanoBytes()
            ));
        }

        return fotos;
    }
}
