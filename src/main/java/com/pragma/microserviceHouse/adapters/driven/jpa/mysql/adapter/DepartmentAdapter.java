package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.DepartmentEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.IDepartmentEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.IDepartmentRepository;
import com.pragma.microserviceHouse.domain.model.Department;
import com.pragma.microserviceHouse.domain.spi.IDepartmentPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DepartmentAdapter implements IDepartmentPersistencePort {

    private final IDepartmentRepository departmentRepository;
    private final IDepartmentEntityMapper departmentEntityMapper;

    @Override
    public void saveDepartment(Department department) {
        DepartmentEntity entity = departmentEntityMapper.toEntity(department);
        departmentRepository.save(entity);
    }

    @Override
    public List<Department> searchDepartments(String query, int page, int size, String sortBy, boolean ascending) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return departmentRepository.findByNameContainingIgnoreCase(query, pageable)
                .stream()
                .map(departmentEntityMapper::toModel)
                .toList();
    }

    @Override
    public long countAllDepartments() {
        return departmentRepository.count();
    }

    @Override
    public boolean existsByDepartmentIgnoreCase(String departmentName) {
        return departmentRepository.existsByNameIgnoreCase(departmentName);
    }
}