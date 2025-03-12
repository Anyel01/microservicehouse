package com.pragma.microserviceHouse.domain.api;

import com.pragma.microserviceHouse.domain.model.Location;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;

public interface ILocationServicePort {
    void saveLocation(Location location);
    Page<Location> searchLocations(String query, Pageable pageable, String sortBy, boolean ascending);
}
