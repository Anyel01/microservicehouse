package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.exception.CategoryAlreadyExistsException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.microserviceHouse.domain.api.ICategoryServicePort;
import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;

import java.util.Collections;
import java.util.List;

import static com.pragma.microserviceHouse.domain.util.CategoryValidationConstants.*;

public class CategoryUseCase implements ICategoryServicePort {

    private final ICategoryPersistencePort categoryPersistencePort;

    public CategoryUseCase(ICategoryPersistencePort categoryPersistencePort) {
        this.categoryPersistencePort = categoryPersistencePort;
    }

    @Override
    public void saveCategory(Category category) {
        try {
            categoryPersistencePort.getCategory(category.getName());
            throw new CategoryAlreadyExistsException();
        } catch (ElementNotFoundException e) {
            // No existe, así que se puede guardar
        }

        if (category.getName() == null || category.getName().isEmpty() ||
                category.getDescription() == null || category.getDescription().isEmpty()) {
          throw new IllegalArgumentException(EMPTY_FIELDS_ERROR);
        }

        if (category.getName().length() > NAME_MAX_LENGTH || category.getDescription().length() > DESCRIPTION_MAX_LENGTH) {
            throw new IllegalArgumentException(FIELD_LENGTH_EXCEEDED_ERROR);
        }

        categoryPersistencePort.saveCategory(category);
    }


    @Override
    public Category getCategory(String name) {
        return categoryPersistencePort.getCategory(name);
    }

    @Override
    public List<Category> getAllCategories(Integer page, Integer size) {
        List<Category> categories = categoryPersistencePort.getAllCategories(page, size);
        if (categories.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categories;
    }

    @Override
    public List<Category> getCategories(Integer page, Integer size, boolean ascending, String name) {
        if (name != null && !name.isBlank()) {
            Category category = categoryPersistencePort.getCategory(name);
            return Collections.singletonList(category);
        }

        List<Category> categories = categoryPersistencePort.getCategories(page, size, ascending);
        if (categories.isEmpty()) {
            throw new NoDataFoundException();
        }

        return categories;
    }


    @Override
    public Long countAllCategories() {
        return categoryPersistencePort.countAllCategories();
    }

    public List<Category> getCategories(int page, int size, boolean asc, String name) {
        if (name != null && !name.isBlank()) {
            Category category = categoryPersistencePort.getCategory(name);
            return Collections.singletonList(category);
        }

        return categoryPersistencePort.getCategories(page, size, asc);
    }

}
