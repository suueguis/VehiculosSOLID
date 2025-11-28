package com.vehiculos.modelos;

import com.vehiculos.interfaces.Conducible;
import com.vehiculos.interfaces.Vehiculo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Representa una motocicleta.
 * Similar al coche, pero con diferente descripción.
 * Cumple LSP: puede usarse como un Vehiculo sin causar errores.
 */
public final class Motocicleta implements Vehiculo, Conducible {

    private static final Logger LOGGER = LoggerFactory.getLogger(Motocicleta.class);
    private static final String TIPO = "Motocicleta";

    @Override
    public String obtenerTipo() {
        return TIPO;
    }

    @Override
    public String obtenerDescripcion() {
        return "Vehículo de dos ruedas con motor";
    }

    @Override
    public void encender() {
        LOGGER.info("La motocicleta ha sido encendida");
    }

    @Override
    public void acelerar(final int velocidad) {
        if (velocidad <= 0) {
            LOGGER.warn("La velocidad debe ser mayor que cero");
            return;
        }

        LOGGER.info("La motocicleta acelera a {} km/h", velocidad);
    }

    @Override
    public void frenar() {
        LOGGER.info("La motocicleta está frenando");
    }
}
