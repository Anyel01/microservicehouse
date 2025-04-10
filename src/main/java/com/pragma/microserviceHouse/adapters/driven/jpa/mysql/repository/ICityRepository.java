package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICityRepository extends JpaRepository<CityEntity, Long> {
    boolean existsByNameIgnoreCase(String name);
}
