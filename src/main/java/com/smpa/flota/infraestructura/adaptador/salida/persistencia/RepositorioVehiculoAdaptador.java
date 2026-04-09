package com.smpa.flota.infraestructura.adaptador.salida.persistencia;

import com.smpa.flota.aplicacion.puerto.salida.RepositorioVehiculoPuerto;
import com.smpa.flota.dominio.modelo.DocumentoVehiculo;
import com.smpa.flota.dominio.modelo.FotoVehiculo;
import com.smpa.flota.dominio.modelo.Vehiculo;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad.DocumentoVehiculoEntidad;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad.FotoVehiculoEntidad;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.entidad.VehiculoEntidad;
import com.smpa.flota.infraestructura.adaptador.salida.persistencia.mapeador.VehiculoEntidadMapeador;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import java.util.Optional;

@ApplicationScoped
public class RepositorioVehiculoAdaptador implements RepositorioVehiculoPuerto {

    @Inject
    EntityManager em;

    @Inject
    VehiculoEntidadMapeador mapeador;

    // ─────────────────────────────────────────────────────────────────────────
    // GUARDAR
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public Vehiculo guardar(Vehiculo vehiculo) {

        VehiculoEntidad entidad = mapeador.aEntidad(vehiculo);
        em.persist(entidad);
        em.flush();

        // Persistir documentos vinculados
        if (vehiculo.getDocumentos() != null) {
            for (DocumentoVehiculo documento : vehiculo.getDocumentos()) {
                DocumentoVehiculoEntidad docEntidad =
                        mapeador.documentoAEntidad(documento, entidad);
                em.persist(docEntidad);
            }
        }

        // Persistir fotos vinculadas
        if (vehiculo.getFotos() != null) {
            for (FotoVehiculo foto : vehiculo.getFotos()) {
                FotoVehiculoEntidad fotoEntidad =
                        mapeador.fotoAEntidad(foto, entidad);
                em.persist(fotoEntidad);
            }
        }

        em.flush();
        return mapeador.aDominio(entidad);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // BÚSQUEDAS
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return em.createQuery(
                "SELECT v FROM VehiculoEntidad v WHERE v.placa = :placa",
                VehiculoEntidad.class)
                .setParameter("placa", placa)
                .getResultStream()
                .findFirst()
                .map(mapeador::aDominio);
    }

    @Override
    public Optional<Vehiculo> buscarPorNumeroChassis(String numeroChassis) {
        return em.createQuery(
                "SELECT v FROM VehiculoEntidad v WHERE v.numeroChassis = :numeroChassis",
                VehiculoEntidad.class)
                .setParameter("numeroChassis", numeroChassis)
                .getResultStream()
                .findFirst()
                .map(mapeador::aDominio);
    }

    @Override
    public Optional<Vehiculo> buscarPorNumeroMotor(String numeroMotor) {
        return em.createQuery(
                "SELECT v FROM VehiculoEntidad v WHERE v.numeroMotor = :numeroMotor",
                VehiculoEntidad.class)
                .setParameter("numeroMotor", numeroMotor)
                .getResultStream()
                .findFirst()
                .map(mapeador::aDominio);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // EXISTENCIA
    // ─────────────────────────────────────────────────────────────────────────

    @Override
public boolean existePorPlaca(String placa) {
    Long cantidad = (Long) em.createQuery(
            "SELECT COUNT(v) FROM VehiculoEntidad v WHERE v.placa = :placa")
            .setParameter("placa", placa)
            .getSingleResult();
    return cantidad != null && cantidad > 0;
}

@Override
public boolean existePorNumeroChassis(String numeroChassis) {
    Long cantidad = (Long) em.createQuery(
            "SELECT COUNT(v) FROM VehiculoEntidad v WHERE v.numeroChassis = :numeroChassis")
            .setParameter("numeroChassis", numeroChassis)
            .getSingleResult();
    return cantidad != null && cantidad > 0;
}

@Override
public boolean existePorNumeroMotor(String numeroMotor) {
    Long cantidad = (Long) em.createQuery(
            "SELECT COUNT(v) FROM VehiculoEntidad v WHERE v.numeroMotor = :numeroMotor")
            .setParameter("numeroMotor", numeroMotor)
            .getSingleResult();
    return cantidad != null && cantidad > 0;
}
}