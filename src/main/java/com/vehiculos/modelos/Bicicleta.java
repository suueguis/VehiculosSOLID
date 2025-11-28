package com.vehiculos.modelos;

import com.vehiculos.interfaces.Pedaleable;
import com.vehiculos.interfaces.Vehiculo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Representa una bicicleta (sin motor).
 * No implementa Conducible para cumplir con ISP.
 */
public final class Bicicleta implements Vehiculo, Pedaleable {

    private static final Logger LOGGER = LoggerFactory.getLogger(Bicicleta.class);
    private static final String TIPO = "Bicicleta";

    @Override
    public String obtenerTipo() {
        return TIPO;
    }

    @Override
    public String obtenerDescripcion() {
        return "Vehículo de dos ruedas sin motor";
    }

    @Override
    public void pedalear(final int intensidad) {
        if (intensidad <= 0) {
            LOGGER.warn("La intensidad del pedaleo debe ser mayor que cero");
            return;
        }

        LOGGER.info("La bicicleta avanza con intensidad {}", intensidad);
    }

    @Override
    public void frenar() {
        LOGGER.info("La bicicleta está frenando");
    }
}
