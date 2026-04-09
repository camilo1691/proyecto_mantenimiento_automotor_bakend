package com.smpa.flota.aplicacion.puerto.salida;

import java.io.InputStream;

public interface AlmacenamientoDocumentoPuerto {

    /**
     * Almacena un archivo (documento o foto) en el sistema de archivos.
     *
     * @param inputStream  flujo de bytes del archivo
     * @param nombreArchivo nombre original del archivo
     * @param subCarpeta   subcarpeta destino (ej: "documentos", "fotos")
     * @return ruta relativa donde quedó guardado el archivo
     */
    String almacenar(InputStream inputStream, String nombreArchivo, String subCarpeta);

    /**
     * Elimina un archivo del sistema de almacenamiento.
     *
     * @param rutaArchivo ruta relativa del archivo a eliminar
     */
    void eliminar(String rutaArchivo);

    /**
     * Verifica si un archivo existe en el almacenamiento.
     *
     * @param rutaArchivo ruta relativa del archivo
     * @return true si existe
     */
    boolean existe(String rutaArchivo);
}