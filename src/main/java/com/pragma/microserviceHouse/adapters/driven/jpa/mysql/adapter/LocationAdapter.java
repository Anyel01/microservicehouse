package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ILocationEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ILocationRepository;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LocationAdapter implements ILocationPersistencePort {

    private final ILocationRepository locationRepository;
    private final ILocationEntityMapper locationEntityMapper;

    @Override
    public void saveLocation(Location location) {
        // Validaciones previas pueden ir en el UseCase
        LocationEntity entity = locationEntityMapper.toEntity(location);
        locationRepository.save(entity);
    }
}
