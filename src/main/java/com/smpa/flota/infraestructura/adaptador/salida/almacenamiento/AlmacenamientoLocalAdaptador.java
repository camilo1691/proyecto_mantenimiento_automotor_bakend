package com.smpa.flota.infraestructura.adaptador.salida.almacenamiento;

import com.smpa.flota.aplicacion.puerto.salida.AlmacenamientoDocumentoPuerto;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@ApplicationScoped
public class AlmacenamientoLocalAdaptador implements AlmacenamientoDocumentoPuerto {

    @ConfigProperty(name = "smpa.storage.upload-dir", defaultValue = "./uploads")
    String directorioBase;

    // ─────────────────────────────────────────────────────────────────────────
    // ALMACENAR
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public String almacenar(InputStream inputStream, String nombreArchivo, String subCarpeta) {

        try {
            // 1. Construir la ruta destino
            Path directorioDestino = Paths.get(directorioBase, subCarpeta);

            // 2. Crear los directorios si no existen
            Files.createDirectories(directorioDestino);

            // 3. Generar nombre único para evitar colisiones
            String nombreUnico = generarNombreUnico(nombreArchivo);

            // 4. Ruta completa del archivo
            Path rutaArchivo = directorioDestino.resolve(nombreUnico);

            // 5. Copiar el contenido del stream al archivo
            Files.copy(inputStream, rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

            // 6. Retornar la ruta relativa (sin el directorio base)
            return subCarpeta + "/" + nombreUnico;

        } catch (IOException e) {
            throw new RuntimeException(
                    "Error al almacenar el archivo '" + nombreArchivo + "': " + e.getMessage(), e
            );
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // ELIMINAR
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void eliminar(String rutaRelativa) {
        try {
            Path rutaCompleta = Paths.get(directorioBase, rutaRelativa);

            if (Files.exists(rutaCompleta)) {
                Files.delete(rutaCompleta);
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Error al eliminar el archivo '" + rutaRelativa + "': " + e.getMessage(), e
            );
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // EXISTE
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean existe(String rutaRelativa) {
        Path rutaCompleta = Paths.get(directorioBase, rutaRelativa);
        return Files.exists(rutaCompleta);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MÉTODO AUXILIAR
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Genera un nombre único para el archivo combinando:
     * - Timestamp: para ordenar cronológicamente
     * - UUID corto: para garantizar unicidad absoluta
     * - Extensión original: para mantener el tipo de archivo
     *
     * Ejemplo: 20250405_143022_a3f9b2c1.pdf
     */
    private String generarNombreUnico(String nombreOriginal) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        String uuidCorto = UUID.randomUUID().toString().replace("-", "").substring(0, 8);

        String extension = obtenerExtension(nombreOriginal);

        return timestamp + "_" + uuidCorto + extension;
    }

    /**
     * Extrae la extensión de un nombre de archivo.
     * Ejemplo: "documento.pdf" → ".pdf"
     */
    private String obtenerExtension(String nombreArchivo) {
        if (nombreArchivo == null || !nombreArchivo.contains(".")) {
            return "";
        }
        return nombreArchivo.substring(nombreArchivo.lastIndexOf(".")).toLowerCase();
    }
}