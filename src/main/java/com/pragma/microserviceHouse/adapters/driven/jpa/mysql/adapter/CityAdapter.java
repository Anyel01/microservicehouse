package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CityEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ICityEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ICityRepository;
import com.pragma.microserviceHouse.domain.model.City;
import com.pragma.microserviceHouse.domain.spi.ICityPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CityAdapter implements ICityPersistencePort {

    private final ICityRepository cityRepository;
    private final ICityEntityMapper cityEntityMapper;

    @Override
    public void saveCity(City city) {
        CityEntity entity = cityEntityMapper.toEntity(city);
        cityRepository.save(entity);
    }
}
