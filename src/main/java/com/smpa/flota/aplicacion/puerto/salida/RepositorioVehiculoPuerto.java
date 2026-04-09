package com.smpa.flota.aplicacion.puerto.salida;

import com.smpa.flota.dominio.modelo.Vehiculo;
import java.util.Optional;

public interface RepositorioVehiculoPuerto {

    /**
     * Guarda un vehículo nuevo en la base de datos.
     *
     * @param vehiculo objeto de dominio a persistir
     * @return Vehiculo guardado con su ID generado
     */
    Vehiculo guardar(Vehiculo vehiculo);

    /**
     * Busca un vehículo por su placa.
     *
     * @param placa placa a buscar
     * @return Optional con el vehículo si existe
     */
    Optional<Vehiculo> buscarPorPlaca(String placa);

    /**
     * Busca un vehículo por su número de chasis.
     *
     * @param numeroChassis número de chasis a buscar
     * @return Optional con el vehículo si existe
     */
    Optional<Vehiculo> buscarPorNumeroChassis(String numeroChassis);

    /**
     * Busca un vehículo por su número de motor.
     *
     * @param numeroMotor número de motor a buscar
     * @return Optional con el vehículo si existe
     */
    Optional<Vehiculo> buscarPorNumeroMotor(String numeroMotor);

    /**
     * Verifica si ya existe un vehículo con la placa indicada.
     *
     * @param placa placa a verificar
     * @return true si ya existe
     */
    boolean existePorPlaca(String placa);

    /**
     * Verifica si ya existe un vehículo con el número de chasis indicado.
     *
     * @param numeroChassis número de chasis a verificar
     * @return true si ya existe
     */
    boolean existePorNumeroChassis(String numeroChassis);

    /**
     * Verifica si ya existe un vehículo con el número de motor indicado.
     *
     * @param numeroMotor número de motor a verificar
     * @return true si ya existe
     */
    boolean existePorNumeroMotor(String numeroMotor);
}