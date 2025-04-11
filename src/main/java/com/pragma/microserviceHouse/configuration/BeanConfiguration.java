package com.pragma.microserviceHouse.configuration;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter.CategoryAdapter;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter.HouseAdapter;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter.LocationAdapter;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ICategoryEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.IHouseEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ILocationEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ICategoryRepository;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.IHouseRepository;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ILocationRepository;
import com.pragma.microserviceHouse.domain.api.ICategoryServicePort;
import com.pragma.microserviceHouse.domain.api.IHouseServicePort;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.api.usecase.CategoryUseCase;
import com.pragma.microserviceHouse.domain.api.usecase.HouseUseCase;
import com.pragma.microserviceHouse.domain.api.usecase.LocationUseCase;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;
import com.pragma.microserviceHouse.domain.spi.IHousePersistencePort;
import com.pragma.microserviceHouse.domain.spi.ILocationPersistencePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;


@Configuration
public class BeanConfiguration {

    private final ICategoryRepository categoryRepository;
    private final ICategoryEntityMapper categoryEntityMapper;
    private final ILocationRepository locationRepository;
    private final ILocationEntityMapper locationEntityMapper;
    private final IHouseRepository houseRepository;
    private final IHouseEntityMapper houseEntityMapper;


    @Autowired

    public BeanConfiguration(ICategoryRepository categoryRepository,
                             ICategoryEntityMapper categoryEntityMapper,
                             ILocationRepository locationRepository,
                             ILocationEntityMapper locationEntityMapper,
                             IHouseRepository houseRepository,
                             IHouseEntityMapper houseEntityMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryEntityMapper = categoryEntityMapper;
        this.locationRepository = locationRepository;
        this.locationEntityMapper = locationEntityMapper;
        this.houseRepository = houseRepository;
        this.houseEntityMapper = houseEntityMapper;
    }

    // Beans para Category
    @Bean
    public ICategoryPersistencePort categoryPersistencePort() {
        return new CategoryAdapter(categoryRepository, categoryEntityMapper);
    }

    @Bean
    public ICategoryServicePort categoryServicePort() {
        return new CategoryUseCase(categoryPersistencePort());
    }

    // Beans para Location
    @Bean
    public ILocationPersistencePort locationPersistencePort() {
        return new LocationAdapter(locationRepository, locationEntityMapper);
    }

    @Bean
    public ILocationServicePort locationServicePort() {
        return new LocationUseCase(locationPersistencePort());
    }

    @Bean
    public IHousePersistencePort housePersistencePort() {
        return new HouseAdapter(houseRepository, houseEntityMapper);
    }
    @Bean
    public IHouseServicePort houseServicePort() {
        return new HouseUseCase(housePersistencePort());
    }

}