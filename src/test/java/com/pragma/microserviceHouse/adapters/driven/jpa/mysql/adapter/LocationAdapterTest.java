package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ILocationEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ILocationRepository;
import com.pragma.microserviceHouse.domain.model.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    void saveLocation_ShouldSaveEntity_WhenValidLocation() {
        // Arrange
        Location location = new Location(null, "Bogotá", "Capital", "Cundinamarca", "Centro");
        LocationEntity locationEntity = new LocationEntity();

        when(locationEntityMapper.toEntity(location)).thenReturn(locationEntity);

        // Act
        locationAdapter.saveLocation(location);

        // Assert
        verify(locationRepository, times(1)).save(locationEntity);
    }

    @Test
    void searchLocations_ShouldReturnList_WhenMatchesFound() {
        // Arrange
        String query = "bogotá";
        String sortBy = "city";
        boolean ascending = true;
        int page = 0;
        int size = 5;

        Sort.Direction direction = Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        LocationEntity locationEntity = new LocationEntity();
        locationEntity.setId(1L);
        locationEntity.setCity("Bogotá");

        Location locationModel = new Location(1L, "Bogotá", "Capital", "Cundinamarca", "Centro");

        Page<LocationEntity> pageEntity = new PageImpl<>(List.of(locationEntity));
        when(locationRepository.findByCityIgnoreCaseContainingOrDepartmentIgnoreCaseContaining(query, query, pageable)).thenReturn(pageEntity);
        when(locationEntityMapper.toModel(locationEntity)).thenReturn(locationModel);

        // Act
        List<Location> result = locationAdapter.searchLocations(query, page, size, sortBy, ascending);

        // Assert
        assertEquals(1, result.size());
        assertEquals("Bogotá", result.get(0).getCity());
        verify(locationRepository, times(1)).findByCityIgnoreCaseContainingOrDepartmentIgnoreCaseContaining(query, query, pageable);
        verify(locationEntityMapper, times(1)).toModel(locationEntity);
    }

    @Test
    void countAllLocations_ShouldReturnTotalCount() {
        // Arrange
        long expectedCount = 10L;
        when(locationRepository.count()).thenReturn(expectedCount);

        // Act
        long result = locationAdapter.countAllLocations();

        // Assert
        assertEquals(expectedCount, result);
        verify(locationRepository, times(1)).count();
    }
}
