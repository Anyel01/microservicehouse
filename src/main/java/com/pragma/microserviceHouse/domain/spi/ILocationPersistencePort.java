package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.Location;

public interface ILocationPersistencePort {
    void saveLocation(Location location);
}
