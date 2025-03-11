package com.pragma.microserviceHouse.domain.api;

import com.pragma.microserviceHouse.domain.model.Location;

public interface ILocationServicePort {
    void saveLocation(Location location);

}
