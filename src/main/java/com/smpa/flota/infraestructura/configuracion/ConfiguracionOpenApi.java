package com.smpa.flota.infraestructura.configuracion;

import jakarta.ws.rs.core.Application;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.info.License;

@OpenAPIDefinition(
    info = @Info(
        title       = "SMPA - Sistema de Mantenimiento Preventivo Automotor",
        version     = "1.0.0",
        description = "API REST para la gestión de flotas vehiculares y " +
                      "mantenimiento preventivo de taxis",
        contact = @Contact(
            name  = "Equipo SMPA",
            email = "soporte@smpa.com"
        ),
        license = @License(
            name = "Apache 2.0",
            url  = "https://www.apache.org/licenses/LICENSE-2.0"
        )
    )
)
public class ConfiguracionOpenApi extends Application {
}