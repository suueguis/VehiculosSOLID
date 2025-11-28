package com.vehiculos.gestion;

import com.vehiculos.interfaces.Vehiculo;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Representa el estacionamiento (almacén de vehículos).
 * Solo se encarga de guardar y devolver la lista de vehículos.
 */
public class Estacionamiento {

    // Lista thread-safe para evitar problemas en entornos concurrentes
    private final List<Vehiculo> vehiculos;

    public Estacionamiento() {
        this.vehiculos = new CopyOnWriteArrayList<>();
    }

    /**
     * Agrega un vehículo al estacionamiento.
     */
    public void agregar(final Vehiculo vehiculo) {
        if (vehiculo != null) {
            vehiculos.add(vehiculo);
        }
    }

    /**
     * Devuelve una lista inmodificable para proteger los datos internos.
     */
    public List<Vehiculo> obtenerVehiculos() {
        return Collections.unmodifiableList(vehiculos);
    }
}
