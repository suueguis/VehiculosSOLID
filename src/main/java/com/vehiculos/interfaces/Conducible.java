package com.vehiculos.interfaces;

/**
 * Interfaz destinada solo a vehículos que tienen motor
 * y pueden ser conducidos (coche y motocicleta).
 *
 * Aplica el principio ISP (Interface Segregation Principle)
 * porque evita que clases como la bicicleta implementen métodos innecesarios.
 */
public interface Conducible {

    /**
     * Enciende el vehículo.
     */
    void encender();

    /**
     * Acelera el vehículo a una velocidad determinada.
     * @param velocidad velocidad en km/h
     */
    void acelerar(int velocidad);

    /**
     * Reduce la velocidad del vehículo.
     */
    void frenar();
}
