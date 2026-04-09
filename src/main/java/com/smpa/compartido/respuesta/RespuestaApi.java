package com.smpa.compartido.respuesta;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RespuestaApi<T> {

    private boolean exitoso;
    private String mensaje;
    private @SuppressWarnings("null") T datos = null;
    private Object errores;
    private LocalDateTime timestamp;

    // ─── Constructor privado — usar métodos estáticos ─────────────────────────
    private RespuestaApi() {
        this.timestamp = LocalDateTime.now();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MÉTODOS ESTÁTICOS DE FÁBRICA
    // ─────────────────────────────────────────────────────────────────────────

    public static <T> RespuestaApi<T> exito(T datos, String mensaje) {
        RespuestaApi<T> respuesta = new RespuestaApi<>();
        respuesta.exitoso = true;
        respuesta.mensaje  = mensaje;
        respuesta.datos    = datos;
        return respuesta;
    }

    public static <T> RespuestaApi<T> error(String mensaje, Object errores) {
        RespuestaApi<T> respuesta = new RespuestaApi<>();
        respuesta.exitoso = false;
        respuesta.mensaje  = mensaje;
        respuesta.errores  = errores;
        return respuesta;
    }

    public static <T> RespuestaApi<T> error(String mensaje) {
        return error(mensaje, null);
    }

    // ─── Getters ──────────────────────────────────────────────────────────────
    public boolean isExitoso()       { return exitoso;   }
    public String getMensaje()       { return mensaje;   }
    public T getDatos()              { return datos;     }
    public Object getErrores()       { return errores;   }
    public LocalDateTime getTimestamp() { return timestamp; }
}