package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.Location;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;

public interface ILocationPersistencePort {
    void saveLocation(Location location);
    Page<Location> searchLocations(String query, Pageable pageable, String sortBy, boolean ascending);
}
