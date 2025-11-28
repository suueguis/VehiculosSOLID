package com.vehiculos;

import com.vehiculos.gestion.Estacionamiento;
import com.vehiculos.gestion.EstacionamientoService;
import com.vehiculos.modelos.Bicicleta;
import com.vehiculos.modelos.Coche;
import com.vehiculos.modelos.Motocicleta;

/**
 * Clase principal de ejecución del sistema.
 * Funciona como punto de entrada (entry point).
 */
public class Main {

    private Main() {
        // Previene instanciación
    }

    public static void main(String[] args) {

        // Creamos el estacionamiento
        Estacionamiento estacionamiento = new Estacionamiento();

        // Creamos el servicio que trabaja con el estacionamiento
        EstacionamientoService service = new EstacionamientoService(estacionamiento);

        // Creamos distintos tipos de vehículos (polimorfismo)
        service.registrarVehiculo(new Coche());
        service.registrarVehiculo(new Motocicleta());
        service.registrarVehiculo(new Bicicleta());

        // Mostramos todos los vehículos registrados
        service.listarVehiculos();
    }
}
