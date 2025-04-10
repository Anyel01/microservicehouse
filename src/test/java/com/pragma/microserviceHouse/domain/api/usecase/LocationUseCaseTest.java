package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.InvalidDataException;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.exception.LocationAlreadyExistsException;
import com.pragma.microserviceHouse.domain.model.City;
import com.pragma.microserviceHouse.domain.model.Department;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LocationUseCaseTest {

    @Mock
    private ILocationPersistencePort locationPersistencePort;

    private ILocationServicePort locationUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        locationUseCase = new LocationUseCase(locationPersistencePort);
    }

    @Test
    void saveLocation_validLocation_savesSuccessfully() {
        Department department = new Department(1L, "Antioquia", "05");
        City city = new City(1L, "Medellín", "05001", department);
        Location location = new Location(1L, "Centro", department, city);

        when(locationPersistencePort.existsByDepartmentIgnoreCase("Centro")).thenReturn(false);

        locationUseCase.saveLocation(location);

        verify(locationPersistencePort).saveLocation(location);
    }

    @Test
    void saveLocation_nullNeighborhood_throwsInvalidDataException() {
        Department department = new Department(1L, "Antioquia", "05");
        City city = new City(1L, "Medellín", "05001", department);
        Location location = new Location(1L, null, department, city);

        InvalidDataException exception = assertThrows(InvalidDataException.class, () ->
                locationUseCase.saveLocation(location)
        );

        assertEquals("Neighborhood is required", exception.getMessage());
        verify(locationPersistencePort, never()).saveLocation(any());
    }

    @Test
    void saveLocation_emptyNeighborhood_throwsInvalidDataException() {
        Department department = new Department(1L, "Antioquia", "05");
        City city = new City(1L, "Medellín", "05001", department);
        Location location = new Location(1L, "   ", department, city);

        assertThrows(InvalidDataException.class, () ->
                locationUseCase.saveLocation(location)
        );

        verify(locationPersistencePort, never()).saveLocation(any());
    }

    @Test
    void saveLocation_existingDepartment_throwsLocationAlreadyExistsException() {
        Department department = new Department(1L, "Antioquia", "05");
        City city = new City(1L, "Medellín", "05001", department);
        Location location = new Location(1L, "Centro", department, city);

        when(locationPersistencePort.existsByDepartmentIgnoreCase("Centro")).thenReturn(true);

        assertThrows(LocationAlreadyExistsException.class, () ->
                locationUseCase.saveLocation(location)
        );

        verify(locationPersistencePort, never()).saveLocation(any());
    }

    @Test
    void searchLocations_shouldDelegateToPersistencePort() {
        when(locationPersistencePort.searchLocations("Medellín", 0, 10, "neighborhood", true))
                .thenReturn(List.of());

        List<Location> result = locationUseCase.searchLocations("Medellín", 0, 10, "neighborhood", true);

        verify(locationPersistencePort).searchLocations("Medellín", 0, 10, "neighborhood", true);
        assertNotNull(result);
    }

    @Test
    void countAll_shouldDelegateToPersistencePort() {
        when(locationPersistencePort.countAllLocations()).thenReturn(5L);

        long result = locationUseCase.countAll();

        assertEquals(5L, result);
        verify(locationPersistencePort).countAllLocations();
    }
}



