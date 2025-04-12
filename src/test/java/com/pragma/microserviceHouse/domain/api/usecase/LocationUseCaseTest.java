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
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LocationUseCaseTest {

    @Mock
    private ILocationPersistencePort locationPersistencePort;

    @InjectMocks
    private LocationUseCase locationUseCase;

    private Department dummyDepartment;
    private City dummyCity;

    @BeforeEach
    void setUp() {
        dummyDepartment = new Department(1L, "Antioquia", "CO");
        dummyCity = new City(1L, "Medellín", "05001", dummyDepartment);
    }

    private Location createLocation(Long id, String neighborhood) {
        return new Location(id, neighborhood, dummyDepartment, dummyCity);
    }

    @Test
    void shouldThrowExceptionIfNeighborhoodIsMissing() {
        Location location = createLocation(null, "  ");

        assertThrows(InvalidDataException.class, () -> locationUseCase.saveLocation(location));
    }

    @Test
    void shouldThrowExceptionIfNeighborhoodAlreadyExists() {
        Location location = createLocation(null, "Laureles");

        Mockito.when(locationPersistencePort.existsByDepartmentIgnoreCase("Laureles")).thenReturn(true);

        assertThrows(LocationAlreadyExistsException.class, () -> locationUseCase.saveLocation(location));
    }

    @Test
    void shouldSaveValidLocation() {
        Location location = createLocation(null, "Envigado");

        Mockito.when(locationPersistencePort.existsByDepartmentIgnoreCase("Envigado")).thenReturn(false);

        locationUseCase.saveLocation(location);

        Mockito.verify(locationPersistencePort).saveLocation(location);
    }

    @Test
    void shouldReturnSearchResults() {
        List<Location> locations = List.of(createLocation(1L, "Bello"));

        Mockito.when(locationPersistencePort.searchLocations("bel", 0, 5, "neighborhood", true)).thenReturn(locations);

        List<Location> result = locationUseCase.searchLocations("bel", 0, 5, "neighborhood", true);

        assertEquals(1, result.size());
    }

    @Test
    void shouldReturnTotalCount() {
        Mockito.when(locationPersistencePort.countAllLocations()).thenReturn(12L);

        long count = locationUseCase.countAll();

        assertEquals(12L, count);
    }
}






