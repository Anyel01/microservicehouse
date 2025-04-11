package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.api.IHouseServicePort;
import com.pragma.microserviceHouse.domain.exception.HouseValidationException;
import com.pragma.microserviceHouse.domain.model.House;
import com.pragma.microserviceHouse.domain.spi.IHousePersistencePort;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public class HouseUseCase implements IHouseServicePort {

    private final IHousePersistencePort housePersistencePort;

    public HouseUseCase(IHousePersistencePort housePersistencePort) {
        this.housePersistencePort = housePersistencePort;
    }

    @Override
    public void publishHouse(House house) {
        LocalDate now = LocalDate.now();
        LocalDate publicationDate = house.getPublicationDate();

        if (publicationDate.getMonth() != now.getMonth() || publicationDate.getYear() != now.getYear()) {
            throw new HouseValidationException("La fecha de publicación debe ser del mes y año actual");
        }

        housePersistencePort.saveHouse(house);
    }
    @Override
    public List<House> getAllHouses(Pageable pageable) {
        return housePersistencePort.getAllHouses(pageable);
    }

    @Override
    public List<House> searchHouses(String query, Pageable pageable) {
        return housePersistencePort.searchHouses(query, pageable);
    }

    @Override
    public long countSearchResults(String query) {
        return housePersistencePort.countSearchResults(query);
    }
}
