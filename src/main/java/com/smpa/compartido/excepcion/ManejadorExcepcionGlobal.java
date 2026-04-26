package com.smpa.compartido.excepcion;

import com.smpa.compartido.respuesta.RespuestaApi;
import com.smpa.flota.dominio.excepcion.ChasisDuplicadoExcepcion;
import com.smpa.flota.dominio.excepcion.MotorDuplicadoExcepcion;
import com.smpa.flota.dominio.excepcion.PlacaDuplicadaExcepcion;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Provider
public class ManejadorExcepcionGlobal implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception excepcion) {

        // ── Placa duplicada — Escenario 2 ─────────────────────────────────────
        if (excepcion instanceof PlacaDuplicadaExcepcion ex) {
            Map<String, Object> detalles = new HashMap<>();
            detalles.put("placa", ex.getPlaca());
            detalles.put("sugerencia", "¿Desea consultar el vehículo existente?");
            detalles.put("accion", "CONSULTAR_VEHICULO_EXISTENTE");

            return Response.status(Response.Status.CONFLICT)
                    .entity(RespuestaApi.error(ex.getMessage(), detalles))
                    .build();
        }

        // ── Chasis duplicado — Escenario 3 ───────────────────────────────────
        if (excepcion instanceof ChasisDuplicadoExcepcion ex) {
            Map<String, Object> detalles = new HashMap<>();
            detalles.put("numeroChassis", ex.getNumeroChassis());
            detalles.put("placaExistente", ex.getPlacaExistente());

            return Response.status(Response.Status.CONFLICT)
                    .entity(RespuestaApi.error(ex.getMessage(), detalles))
                    .build();
        }

        // ── Motor duplicado — Escenario 3 ─────────────────────────────────────
        if (excepcion instanceof MotorDuplicadoExcepcion ex) {
            Map<String, Object> detalles = new HashMap<>();
            detalles.put("numeroMotor", ex.getNumeroMotor());
            detalles.put("placaExistente", ex.getPlacaExistente());

            return Response.status(Response.Status.CONFLICT)
                    .entity(RespuestaApi.error(ex.getMessage(), detalles))
                    .build();
        }

        // ── Documento vencido / estado inválido — Escenario 5 ────────────────
        if (excepcion instanceof IllegalStateException ex) {
            Map<String, Object> detalles = new HashMap<>();
            detalles.put("sugerencia", "Guarde como Pre-registro o actualice el documento");
            detalles.put("accion", "GUARDAR_COMO_PRE_REGISTRO");

            return Response.status(Response.Status.fromStatusCode(422))
                    .entity(RespuestaApi.error(ex.getMessage(), detalles))
                    .build();
        }

        // ── Validaciones de campos y archivos — Escenario 6 ──────────────────
        if (excepcion instanceof IllegalArgumentException ex) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(RespuestaApi.error(ex.getMessage()))
                    .build();
        }

        // ── Violaciones de Jakarta Validation (@NotBlank, @Min, etc.) ─────────
        if (excepcion instanceof ConstraintViolationException ex) {
            Map<String, String> erroresCampos = extraerErroresCampos(
                    ex.getConstraintViolations()
            );
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(RespuestaApi.error(
                            "Errores de validación en los campos", erroresCampos))
                    .build();
        }

        // ── Error genérico ────────────────────────────────────────────────────
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
        .entity(RespuestaApi.error(
                // ✅ Ahora muestra el mensaje real del error
                "Error interno: " + excepcion.getMessage() + 
                (excepcion.getCause() != null ? 
                " | Causa: " + excepcion.getCause().getMessage() : "")
        ))
        .build();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MÉTODO AUXILIAR
    // ─────────────────────────────────────────────────────────────────────────

    private Map<String, String> extraerErroresCampos(
            Set<ConstraintViolation<?>> violaciones) {

        Map<String, String> errores = new HashMap<>();
        for (ConstraintViolation<?> violacion : violaciones) {
            String campo   = violacion.getPropertyPath().toString();
            String mensaje = violacion.getMessage();
            errores.put(campo, mensaje);
        }
        return errores;
    }
}