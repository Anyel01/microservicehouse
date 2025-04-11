package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.House;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IHousePersistencePort {
    void saveHouse(House house);
    List<House> getAllHouses(Pageable pageable);
    List<House> searchHouses(String query, Pageable pageable);
    long countSearchResults(String query);
}
