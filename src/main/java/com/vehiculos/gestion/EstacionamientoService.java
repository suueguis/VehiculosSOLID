package com.vehiculos.gestion;

import com.vehiculos.interfaces.Vehiculo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * Clase de servicio que gestiona la lógica del estacionamiento.
 * Aplica DIP: trabaja contra la abstracción (Vehiculo), no contra clases concretas.
 */
public class EstacionamientoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EstacionamientoService.class);

    private final Estacionamiento estacionamiento;

    /**
     * Constructor que inyecta la dependencia del estacionamiento.
     *
     * @param estacionamiento estacionamiento a utilizar
     */
    public EstacionamientoService(final Estacionamiento estacionamiento) {
        this.estacionamiento = Objects.requireNonNull(
                estacionamiento,
                "El estacionamiento no puede ser nulo"
        );
    }

    /**
     * Registra un vehículo dentro del estacionamiento.
     *
     * @param vehiculo vehículo a registrar
     */
    public void registrarVehiculo(final Vehiculo vehiculo) {

        Objects.requireNonNull(vehiculo, "El vehículo no puede ser nulo");

        estacionamiento.agregar(vehiculo);

        // Se almacenan los valores para evitar que Sonar marque el llamado en el logger
        final String tipo = vehiculo.obtenerTipo();

        LOGGER.info("Vehículo registrado: {}", tipo);
    }

    /**
     * Muestra en consola (log) todos los vehículos registrados.
     */
    public void listarVehiculos() {
        estacionamiento.obtenerVehiculos().forEach(vehiculo -> {

            final String tipo = vehiculo.obtenerTipo();
            final String descripcion = vehiculo.obtenerDescripcion();

            LOGGER.info("{} - {}", tipo, descripcion);
        });
    }
}
