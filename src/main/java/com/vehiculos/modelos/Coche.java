package com.vehiculos.modelos;

import com.vehiculos.interfaces.Conducible;
import com.vehiculos.interfaces.Vehiculo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Clase concreta que representa un coche.
 * Cumple SRP: solo se encarga del comportamiento de un coche.
 * Implementa Vehiculo + Conducible.
 */
public final class Coche implements Vehiculo, Conducible {

    private static final Logger LOGGER = LoggerFactory.getLogger(Coche.class);
    private static final String TIPO = "Coche";

    @Override
    public String obtenerTipo() {
        return TIPO;
    }

    @Override
    public String obtenerDescripcion() {
        return "Vehículo de cuatro ruedas con motor";
    }

    @Override
    public void encender() {
        LOGGER.info("El coche ha sido encendido");
    }

    @Override
    public void acelerar(final int velocidad) {
        // Validación para evitar valores incorrectos
        if (velocidad <= 0) {
            LOGGER.warn("La velocidad debe ser mayor que cero");
            return;
        }

        LOGGER.info("El coche acelera a {} km/h", velocidad);
    }

    @Override
    public void frenar() {
        LOGGER.info("El coche está frenando");
    }
}
