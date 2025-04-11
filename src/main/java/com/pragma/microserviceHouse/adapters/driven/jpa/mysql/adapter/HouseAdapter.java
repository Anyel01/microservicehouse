package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.HouseEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.IHouseEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.IHouseRepository;
import com.pragma.microserviceHouse.domain.model.House;
import com.pragma.microserviceHouse.domain.spi.IHousePersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class HouseAdapter implements IHousePersistencePort {

    private final IHouseRepository houseRepository;
    private final IHouseEntityMapper houseEntityMapper;

    @Override
    public void saveHouse(House house) {
        HouseEntity entity = houseEntityMapper.toEntity(house);
        houseRepository.save(entity);
    }

    @Override
    public List<House> getAllHouses(Pageable pageable) {
        return houseRepository.findAll(pageable)
                .stream()
                .map(houseEntityMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<House> searchHouses(String query, Pageable pageable) {
        return houseRepository
                .findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query, pageable)
                .stream()
                .map(houseEntityMapper::toModel)
                .toList();
    }

    @Override
    public long countSearchResults(String query) {
        return houseRepository.countByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query);
    }
}
