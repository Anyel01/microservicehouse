package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;


import java.util.List;

public class LocationUseCase implements ILocationServicePort {

    private final ILocationPersistencePort locationPersistencePort;

    public LocationUseCase(ILocationPersistencePort locationPersistencePort) {
        this.locationPersistencePort = locationPersistencePort;
    }

    @Override
    public void saveLocation(Location location) {
        locationPersistencePort.saveLocation(location);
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

