package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface ILocationRepository extends JpaRepository<LocationEntity, Long> {
    boolean existsByDepartmentIgnoreCase(String department);

    Page<LocationEntity> findByCityIgnoreCaseContainingOrDepartmentIgnoreCaseContaining(
            String city, String department, Pageable pageable
    );

}
