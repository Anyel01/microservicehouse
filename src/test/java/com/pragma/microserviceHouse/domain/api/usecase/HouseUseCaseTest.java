package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.exception.HouseValidationException;
import com.pragma.microserviceHouse.domain.model.*;
import com.pragma.microserviceHouse.domain.spi.IHousePersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class HouseUseCaseTest {

    @Mock
    private IHousePersistencePort housePersistencePort;

    @InjectMocks
    private HouseUseCase houseUseCase;

    private Department dummyDepartment;
    private City dummyCity;
    private Location dummyLocation;
    private Category dummyCategory;

    @BeforeEach
    void setUp() {
        dummyDepartment = new Department(1L, "Antioquia", "CO");
        dummyCity = new City(1L, "Medellín", "05001", dummyDepartment);
        dummyLocation = new Location(1L, "Envigado", dummyDepartment, dummyCity);
        dummyCategory = new Category("1", "Residencial", "Viviendas residenciales");

    }

    private House createHouseWithDate(LocalDate publicationDate) {
        return new House(
                1L,
                "Casa bonita",
                "Hermosa casa familiar",
                dummyCategory,
                3,
                2,
                new BigDecimal("320000.00"),
                dummyLocation,
                publicationDate,
                HouseStatus.PUBLICADA
        );
    }

    @Test
    void shouldThrowExceptionIfPublicationDateIsNotCurrentMonthOrYear() {
        House house = createHouseWithDate(LocalDate.of(2022, 5, 10));

        assertThrows(HouseValidationException.class, () -> houseUseCase.publishHouse(house));
    }

    @Test
    void shouldPublishHouseWithValidDate() {
        House house = createHouseWithDate(LocalDate.now());

        houseUseCase.publishHouse(house);

        Mockito.verify(housePersistencePort).saveHouse(house);
    }

    @Test
    void shouldReturnAllHouses() {
        List<House> houses = List.of(createHouseWithDate(LocalDate.now()));
        Pageable pageable = PageRequest.of(0, 5);

        Mockito.when(housePersistencePort.getAllHouses(pageable)).thenReturn(houses);

        List<House> result = houseUseCase.getAllHouses(pageable);

        assertEquals(1, result.size());
    }

    @Test
    void shouldSearchHouses() {
        List<House> houses = List.of(createHouseWithDate(LocalDate.now()));
        Pageable pageable = PageRequest.of(0, 5);

        Mockito.when(housePersistencePort.searchHouses("casa", pageable)).thenReturn(houses);

        List<House> result = houseUseCase.searchHouses("casa", pageable);

        assertEquals(1, result.size());
    }

    @Test
    void shouldCountSearchResults() {
        Mockito.when(housePersistencePort.countSearchResults("villa")).thenReturn(3L);

        long count = houseUseCase.countSearchResults("villa");

        assertEquals(3L, count);
    }
}

