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
    void testSaveLocation() {
        Location location = new Location(null, "Bogotá", "Capital de Colombia", "Cundinamarca", "Centro del país");
        locationUseCase.saveLocation(location);
        verify(locationPersistencePort, times(1)).saveLocation(location);
    }

    @Test
    void testSearchLocations() {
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
        assertEquals(expectedList.size(), result.size());
        assertEquals(expectedList.get(0), result.get(0));
        verify(locationPersistencePort, times(1)).searchLocations(query, page, size, sortBy, ascending);
    }
}

