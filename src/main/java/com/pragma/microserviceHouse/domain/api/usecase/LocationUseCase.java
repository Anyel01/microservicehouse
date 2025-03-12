package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;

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
    public Page<Location> searchLocations(String query, Pageable pageable, String sortBy, boolean ascending) {
        return locationPersistencePort.searchLocations(query, pageable, sortBy, ascending);
    }

}
