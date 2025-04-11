package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.HouseEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IHouseRepository extends JpaRepository<HouseEntity, Long> {

    List<HouseEntity> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description, Pageable pageable);

    long countByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);
}
