package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.City;

public interface ICityPersistencePort {
    void saveCity(City city);
}
