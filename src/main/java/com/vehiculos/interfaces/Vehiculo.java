package com.vehiculos.interfaces;

/**
 * Interfaz base para todos los tipos de vehículos.
 * Aplica el principio de Sustitución de Liskov (LSP),
 * ya que cualquier tipo de vehículo puede ser tratado como Vehiculo.
 */
public interface Vehiculo {

    /**
     * Retorna el tipo de vehículo (Coche, Motocicleta, Bicicleta, etc).
     */
    String obtenerTipo();

    /**
     * Retorna una descripción general del vehículo.
     */
    String obtenerDescripcion();
}
