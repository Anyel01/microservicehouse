package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.InvalidDataException;
import com.pragma.microserviceHouse.domain.exception.LocationAlreadyExistsException;
import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import com.pragma.microserviceHouse.domain.util.LocationValidationConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;

class LocationUseCaseTest {

    private ILocationPersistencePort locationPersistencePort;
    private LocationUseCase locationUseCase;

    @BeforeEach
    void setUp() {
        locationPersistencePort = mock(ILocationPersistencePort.class);
        locationUseCase = new LocationUseCase(locationPersistencePort);
    }

    @Test
    void saveLocation_ShouldDelegateToPersistencePort() {
        // Arrange
        Location location = new Location(null, "Bogotá", "Capital de Colombia", "Cundinamarca", "Centro del país");
        when(locationPersistencePort.existsByDepartmentIgnoreCase(location.getDepartment())).thenReturn(false);

        // Act
        locationUseCase.saveLocation(location);

        // Assert
        verify(locationPersistencePort, times(1)).existsByDepartmentIgnoreCase(location.getDepartment());
        verify(locationPersistencePort, times(1)).saveLocation(location);
    }

    @Test
    void saveLocation_ShouldThrowException_WhenLocationAlreadyExists() {
        // Arrange
        Location location = new Location(null, "Bogotá", "Capital de Colombia", "Cundinamarca", "Centro del país");
        when(locationPersistencePort.existsByDepartmentIgnoreCase(location.getDepartment())).thenReturn(true);

        // Act & Assert
        LocationAlreadyExistsException exception = assertThrows(
                LocationAlreadyExistsException.class,
                () -> locationUseCase.saveLocation(location)
        );
        assertEquals(LocationValidationConstants.DEPARTMENT_ALREADY_EXISTS, exception.getMessage());

        verify(locationPersistencePort, times(1)).existsByDepartmentIgnoreCase(location.getDepartment());
        verify(locationPersistencePort, never()).saveLocation(any());
    }

    @Test
    void saveLocation_ShouldThrowException_WhenFieldsAreInvalid() {
        // Arrange - Nombre de ciudad vacío
        Location invalidLocation = new Location(null, "", "Capital", "Cundinamarca", "Centro");

        // Act & Assert
        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> locationUseCase.saveLocation(invalidLocation)
        );
        assertEquals(LocationValidationConstants.CITY_REQUIRED, exception.getMessage());

        verify(locationPersistencePort, never()).existsByDepartmentIgnoreCase(any());
        verify(locationPersistencePort, never()).saveLocation(any());
    }

    @Test
    void searchLocations_ShouldReturnMatchingLocations() {
        // Arrange
        String query = "bogotá";
        int page = 0;
        int size = 5;
        String sortBy = "city";
        boolean ascending = true;

        Location location = new Location(1L, "Bogotá", "Capital de Colombia", "Cundinamarca", "Centro");
        List<Location> expectedList = List.of(location);

        when(locationPersistencePort.searchLocations(query, page, size, sortBy, ascending)).thenReturn(expectedList);

        // Act
        List<Location> result = locationUseCase.searchLocations(query, page, size, sortBy, ascending);

        // Assert
        assertEquals(expectedList, result);
        verify(locationPersistencePort, times(1)).searchLocations(query, page, size, sortBy, ascending);
    }

    @Test
    void searchLocations_ShouldReturnEmptyList_WhenNoMatchesFound() {
        // Arrange
        String query = "unknown";
        int page = 0;
        int size = 5;
        String sortBy = "city";
        boolean ascending = true;

        when(locationPersistencePort.searchLocations(query, page, size, sortBy, ascending)).thenReturn(Collections.emptyList());

        // Act
        List<Location> result = locationUseCase.searchLocations(query, page, size, sortBy, ascending);

        // Assert
        assertTrue(result.isEmpty());
        verify(locationPersistencePort, times(1)).searchLocations(query, page, size, sortBy, ascending);
    }

    @Test
    void countAll_ShouldReturnTotalLocationCount() {
        // Arrange
        long expectedCount = 25L;
        when(locationPersistencePort.countAllLocations()).thenReturn(expectedCount);

        // Act
        long actualCount = locationUseCase.countAll();

        // Assert
        assertEquals(expectedCount, actualCount);
        verify(locationPersistencePort, times(1)).countAllLocations();
    }
}


