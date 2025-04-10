package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CityEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.DepartmentEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ICityEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ICityRepository;
import com.pragma.microserviceHouse.domain.model.City;
import com.pragma.microserviceHouse.domain.model.Department;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CityAdapterTest {

    @Mock
    private ICityRepository cityRepository;

    @Mock
    private ICityEntityMapper cityEntityMapper;

    @InjectMocks
    private CityAdapter cityAdapter;

    @Test
    void saveCity_shouldCallRepositoryWithMappedEntity() {
        City city = new City(1L, "Bogotá", "11001", new Department(1L, "Cundinamarca", "25"));
        CityEntity entity = new CityEntity(1L, "Bogotá", "11001", new DepartmentEntity(1L, "Cundinamarca", "25"));

        when(cityEntityMapper.toEntity(city)).thenReturn(entity);

        cityAdapter.saveCity(city);

        verify(cityEntityMapper).toEntity(city);
        verify(cityRepository).save(entity);
    }

}
