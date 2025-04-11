package com.pragma.microserviceHouse.domain.api;

import com.pragma.microserviceHouse.domain.model.Location;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;


import java.util.List;

public interface ILocationServicePort {
    void saveLocation(Location location);
    List<Location> searchLocations(String query, int page, int size, String sortBy, boolean ascending);
    long countAll();
}

