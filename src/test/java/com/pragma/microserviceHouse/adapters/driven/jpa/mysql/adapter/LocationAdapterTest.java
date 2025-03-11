package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;


import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter.LocationAdapter;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ILocationEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ILocationRepository;
import com.pragma.microserviceHouse.domain.model.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class LocationAdapterTest {

    private ILocationRepository locationRepository;
    private ILocationEntityMapper locationEntityMapper;
    private LocationAdapter locationAdapter;

    @BeforeEach
    void setUp() {
        locationRepository = mock(ILocationRepository.class);
        locationEntityMapper = mock(ILocationEntityMapper.class);
        locationAdapter = new LocationAdapter(locationRepository, locationEntityMapper);
    }

    @Test
    void testSaveLocation() {
        Location location = new Location(null, "Bogotá", "Capital", "Cundinamarca", "Centro");
        LocationEntity locationEntity = new LocationEntity();

        when(locationEntityMapper.toEntity(location)).thenReturn(locationEntity);

        locationAdapter.saveLocation(location);

        verify(locationRepository, times(1)).save(locationEntity);
    }
}
