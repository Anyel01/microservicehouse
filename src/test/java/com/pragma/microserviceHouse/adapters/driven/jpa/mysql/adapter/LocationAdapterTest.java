package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CityEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.DepartmentEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ILocationEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ILocationRepository;
import com.pragma.microserviceHouse.domain.model.City;
import com.pragma.microserviceHouse.domain.model.Department;
import com.pragma.microserviceHouse.domain.model.Location;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LocationAdapterTest {

    @Mock
    private ILocationRepository locationRepository;

    @Mock
    private ILocationEntityMapper locationEntityMapper;

    @InjectMocks
    private LocationAdapter locationAdapter;

    @Test
    void saveLocation_shouldCallRepositoryWithMappedEntity() {
        Department department = new Department(1L, "Antioquia", "05");
        DepartmentEntity departmentEntity = new DepartmentEntity(1L, "Antioquia", "05");
        City city = new City(1L, "Medellín", "05001", department);
        CityEntity cityEntity = new CityEntity(1L, "Medellín", "05001", departmentEntity);

        Location location = new Location(1L, "Centro", department, city);
        LocationEntity entity = new LocationEntity(1L, "Centro", cityEntity, departmentEntity);

        when(locationEntityMapper.toEntity(location)).thenReturn(entity);

        locationAdapter.saveLocation(location);

        verify(locationEntityMapper).toEntity(location);
        verify(locationRepository).save(entity);
    }



    @Test
    void searchLocations_shouldReturnMappedList() {
        String query = "medellin";
        int page = 0, size = 5;
        boolean ascending = true;
        String sortBy = "neighborhood";

        LocationEntity entity = mock(LocationEntity.class);
        Location location = mock(Location.class);

        Page<LocationEntity> pageResult = new PageImpl<>(List.of(entity));
        when(locationRepository.findByCity_NameIgnoreCaseContainingOrCity_Department_NameIgnoreCaseContaining(query, query, PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, sortBy))))
                .thenReturn(pageResult);
        when(locationEntityMapper.toModel(entity)).thenReturn(location);

        List<Location> result = locationAdapter.searchLocations(query, page, size, sortBy, ascending);

        assertEquals(1, result.size());
    }

    @Test
    void countAllLocations_shouldReturnCount() {
        when(locationRepository.count()).thenReturn(15L);

        assertEquals(15L, locationAdapter.countAllLocations());
    }

    @Test
    void existsByDepartmentIgnoreCase_shouldReturnTrue() {
        when(locationRepository.existsByCity_Department_NameIgnoreCase("antioquia")).thenReturn(true);

        assertTrue(locationAdapter.existsByDepartmentIgnoreCase("antioquia"));
    }
}

