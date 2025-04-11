package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.InvalidDataException;
import com.pragma.microserviceHouse.domain.exception.LocationAlreadyExistsException;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import com.pragma.microserviceHouse.domain.util.DepartmentValidationConstants;


import java.util.List;


public class LocationUseCase implements ILocationServicePort {

    private final ILocationPersistencePort locationPersistencePort;

    public LocationUseCase(ILocationPersistencePort locationPersistencePort) {
        this.locationPersistencePort = locationPersistencePort;
    }

    @Override
    public void saveLocation(Location location) {
        validateLocation(location);

        // Si se está usando una ciudad con departamento, esta lógica debería estar en otro puerto
        if (locationPersistencePort.existsByDepartmentIgnoreCase(location.getNeighborhood())) {
            throw new LocationAlreadyExistsException(DepartmentValidationConstants.DEPARTMENT_ALREADY_EXISTS);
        }

        locationPersistencePort.saveLocation(location);
    }

    private void validateLocation(Location location) {
        if (location.getNeighborhood() == null || location.getNeighborhood().trim().isEmpty()) {
            throw new InvalidDataException("Neighborhood is required");
        }

        // Agregar más validaciones si usas campos anidados como city, department, etc.
    }

    @Override
    public List<Location> searchLocations(String query, int page, int size, String sortBy, boolean ascending) {
        return locationPersistencePort.searchLocations(query, page, size, sortBy, ascending);
    }

    @Override
    public long countAll() {
        return locationPersistencePort.countAllLocations();
    }
}


