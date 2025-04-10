package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.DepartmentEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.IDepartmentEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.IDepartmentRepository;
import com.pragma.microserviceHouse.domain.model.Department;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepartmentAdapterTest {

    @Mock
    private IDepartmentRepository departmentRepository;

    @Mock
    private IDepartmentEntityMapper departmentEntityMapper;

    @InjectMocks
    private DepartmentAdapter departmentAdapter;

    @Test
    void saveDepartment_shouldCallRepositoryWithMappedEntity() {
        Department department = new Department(1L, "Cundinamarca", "Departamento del centro de Colombia");
        DepartmentEntity entity = new DepartmentEntity(1L, "Cundinamarca", "Departamento del centro de Colombia");

        when(departmentEntityMapper.toEntity(department)).thenReturn(entity);

        departmentAdapter.saveDepartment(department);

        verify(departmentEntityMapper).toEntity(department);
        verify(departmentRepository).save(entity);
    }

    @Test
    void searchDepartments_shouldReturnMappedResults() {
        DepartmentEntity entity = new DepartmentEntity(1L, "Cundinamarca", "Departamento del centro de Colombia");
        Department model = new Department(1L, "Cundinamarca", "Departamento del centro de Colombia");
        Pageable pageable = PageRequest.of(0, 5, Sort.by("name").ascending());

        when(departmentRepository.findByNameContainingIgnoreCase("anti", pageable))
                .thenReturn(List.of(entity));
        when(departmentEntityMapper.toModel(entity)).thenReturn(model);

        List<Department> result = departmentAdapter.searchDepartments("anti", 0, 5, "name", true);

        assertEquals(1, result.size());
        assertEquals("Cundinamarca", result.get(0).getName());
    }

    @Test
    void countAllDepartments_shouldReturnCount() {
        when(departmentRepository.count()).thenReturn(10L);

        long count = departmentAdapter.countAllDepartments();

        assertEquals(10L, count);
    }

    @Test
    void existsByDepartmentIgnoreCase_shouldReturnTrue() {
        when(departmentRepository.existsByNameIgnoreCase("cundinamarca")).thenReturn(true);

        assertTrue(departmentAdapter.existsByDepartmentIgnoreCase("cundinamarca"));
    }
}
