package com.pragma.microserviceHouse.domain.api;

import com.pragma.microserviceHouse.domain.model.House;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface IHouseServicePort {
    void publishHouse(House house);

    List<House> getAllHouses(Pageable pageable);

    List<House> searchHouses(String query, Pageable pageable);

    long countSearchResults(String query);

}