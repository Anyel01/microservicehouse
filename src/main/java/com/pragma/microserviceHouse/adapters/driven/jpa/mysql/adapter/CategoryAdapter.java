package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CategoryEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.CategoryAlreadyExistsException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ICategoryEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ICategoryRepository;
import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CategoryAdapter implements ICategoryPersistencePort {
    private final ICategoryRepository categoryRepository;
    private final ICategoryEntityMapper categoryEntityMapper;

    @Override
    public boolean existsById(Long id) {
        return categoryRepository.existsById(id);
    }

    @Override
    public void saveCategory(Category category) {
        validateCategory(category);
        CategoryEntity categoryEntity = categoryEntityMapper.toEntity(category);
        categoryRepository.save(categoryEntity);
    }

    private void validateCategory(Category category) {
        if (categoryRepository.findByName(category.getName()).isPresent()) {
            throw new CategoryAlreadyExistsException();
        }

        if (category.getName() == null || category.getName().isEmpty() || category.getDescription() == null || category.getDescription().isEmpty()) {
            throw new IllegalArgumentException("El campo nombre o descripcion de la categoría es obligatorio.");
        }

        if (category.getName().length() > 50 || category.getDescription().length() > 90) {
            throw new IllegalArgumentException("La longitud de los campos nombre o descripcion se han excedida.");
        }

    }


    @Override
    public Category getCategory(String name) {
        CategoryEntity categoryEntity = categoryRepository.findByName(name)
                .orElseThrow(() -> new ElementNotFoundException("Categoría no encontrada con el nombre: " + name));
        return categoryEntityMapper.toModel(categoryEntity);
    }

    @Override
    public List<Category> getAllCategories(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        List<CategoryEntity> categories = categoryRepository.findAll(pageable).getContent();
        if (categories.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoryEntityMapper.toModelList(categories);
    }

    @Override
    public List<Category> getCategories(Pageable pageable) {
        List<CategoryEntity> categories = categoryRepository.findAll(pageable).getContent();
        if (categories.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoryEntityMapper.toModelList(categories);
    }

    @Override
    public List<Category> getCategories(Integer page, Integer size, boolean ascending) {
        Sort sort = Sort.by("name");
        Pageable pageable = PageRequest.of(page, size, ascending ? sort.ascending() : sort.descending());
        Page<CategoryEntity> categoryPage = categoryRepository.findAll(pageable);

        return categoryPage.getContent()
                .stream()
                .map(categoryEntityMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public Long countAllCategories() {
        return categoryRepository.count();
    }
}
