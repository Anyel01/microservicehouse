package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.InvalidDataException;
import com.pragma.microserviceHouse.domain.exception.LocationAlreadyExistsException;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import com.pragma.microserviceHouse.domain.util.CityValidationConstants;


import java.util.List;


public class LocationUseCase implements ILocationServicePort {

    private final ILocationPersistencePort locationPersistencePort;

    public LocationUseCase(ILocationPersistencePort locationPersistencePort) {
        this.locationPersistencePort = locationPersistencePort;
    }


    @Override
    public void saveLocation(Location location) {
        validateLocation(location);

        if (locationPersistencePort.existsByDepartmentIgnoreCase(location.getDepartment())) {
            throw new LocationAlreadyExistsException(CityValidationConstants.DEPARTMENT_ALREADY_EXISTS);
        }

        locationPersistencePort.saveLocation(location);
    }

    private void validateLocation(Location location) {
        if (location.getCity() == null || location.getCity().trim().isEmpty()) {
            throw new InvalidDataException(CityValidationConstants.CITY_REQUIRED);
        }

        if (location.getDepartment() == null || location.getDepartment().trim().isEmpty()) {
            throw new InvalidDataException(CityValidationConstants.DEPARTMENT_REQUIRED);
        }

        if (location.getCityDescription() == null || location.getCityDescription().trim().isEmpty()) {
            throw new InvalidDataException(CityValidationConstants.CITY_DESCRIPTION_REQUIRED);
        }

        if (location.getDepartmentDescription() == null || location.getDepartmentDescription().trim().isEmpty()) {
            throw new InvalidDataException(CityValidationConstants.DEPARTMENT_DESCRIPTION_REQUIRED);
        }

        if (location.getCity().length() > CityValidationConstants.MAX_CITY_NAME_LENGTH) {
            throw new InvalidDataException(CityValidationConstants.CITY_NAME_TOO_LONG);
        }

        if (location.getDepartment().length() > CityValidationConstants.MAX_DEPARTMENT_NAME_LENGTH) {
            throw new InvalidDataException(CityValidationConstants.DEPARTMENT_NAME_TOO_LONG);
        }

        if (location.getCityDescription().length() > CityValidationConstants.MAX_CITY_DESCRIPTION_LENGTH) {
            throw new InvalidDataException(CityValidationConstants.CITY_DESCRIPTION_TOO_LONG);
        }

        if (location.getDepartmentDescription().length() > CityValidationConstants.MAX_DEPARTMENT_DESCRIPTION_LENGTH) {
            throw new InvalidDataException(CityValidationConstants.DEPARTMENT_DESCRIPTION_TOO_LONG);
        }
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

