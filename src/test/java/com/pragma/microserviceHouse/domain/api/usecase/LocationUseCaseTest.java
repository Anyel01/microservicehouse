package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
}
