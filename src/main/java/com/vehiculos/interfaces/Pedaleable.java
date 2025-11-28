package com.vehiculos.interfaces;

/**
 * Esta interfaz se usa únicamente para vehículos sin motor,
 * como la bicicleta.
 *
 * Aplica ISP (interfaces específicas, no generales).
 */
public interface Pedaleable {

    /**
     * Simula el pedaleo de la bicicleta.
     * @param intensidad nivel de esfuerzo del pedaleo
     */
    void pedalear(int intensidad);

    /**
     * Aplica el freno.
     */
    void frenar();
}
