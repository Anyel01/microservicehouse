package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ILocationEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ILocationRepository;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import org.springframework.data.domain.Pageable;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LocationAdapter implements ILocationPersistencePort {

    private final ILocationRepository locationRepository;
    private final ILocationEntityMapper locationEntityMapper;

    @Override
    public void saveLocation(Location location) {
        LocationEntity entity = locationEntityMapper.toEntity(location);
        locationRepository.save(entity);
    }

    @Override
    public List<Location> searchLocations(String query, int page, int size, String sortBy, boolean ascending) {
        Sort.Direction direction = ascending ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<LocationEntity> pageResult = locationRepository
                .findByCity_NameIgnoreCaseContainingOrCity_Department_NameIgnoreCaseContaining(query, query, pageable);

        return pageResult.map(locationEntityMapper::toModel).getContent(); // devuelve solo la lista
    }

    @Override
    public long countAllLocations() {
        return locationRepository.count();
    }

    @Override
    public boolean existsByDepartmentIgnoreCase(String department) {
        return locationRepository.existsByCity_Department_NameIgnoreCase(department);
    }

}
