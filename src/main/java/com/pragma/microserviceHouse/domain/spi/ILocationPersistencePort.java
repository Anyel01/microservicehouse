package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.Location;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;

import java.util.List;

public interface ILocationPersistencePort {
    void saveLocation(Location location);
    List<Location> searchLocations(String query, int page, int size, String sortBy, boolean ascending);
    long countAllLocations();
    boolean existsByDepartmentIgnoreCase(String department);

}
