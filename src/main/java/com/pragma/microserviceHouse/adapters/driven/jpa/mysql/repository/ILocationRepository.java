package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILocationRepository extends JpaRepository<LocationEntity> {
    Page<LocationEntity> findByCityContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
            String city, String department, Pageable pageable
    );

    boolean existsByDepartmentIgnoreCase(String department);
}
