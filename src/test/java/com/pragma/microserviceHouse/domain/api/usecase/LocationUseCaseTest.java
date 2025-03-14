package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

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

        // Act
        locationUseCase.saveLocation(location);

        // Assert
        verify(locationPersistencePort, times(1)).saveLocation(location);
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

