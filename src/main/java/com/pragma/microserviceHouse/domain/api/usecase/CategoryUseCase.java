package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.CategoryAlreadyExistsException;
import com.pragma.microserviceHouse.domain.api.ICategoryServicePort;
import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;

import java.util.List;


public class CategoryUseCase implements ICategoryServicePort {
    private final ICategoryPersistencePort categoryPersistencePort;

    public CategoryUseCase(ICategoryPersistencePort categoryPersistencePort) {
        this.categoryPersistencePort = categoryPersistencePort;
    }

    @Override
    public void saveCategory(Category category) {

        if (categoryPersistencePort.getCategory(category.getName())!=null) {
            throw new CategoryAlreadyExistsException();
        }

        if (category.getName() == null || category.getName().isEmpty() || category.getDescription() == null || category.getDescription().isEmpty()) {
            throw new IllegalArgumentException("El campo nombre o descripcion de la categoría es obligatorio.");
        }

        if (category.getName().length() > 50 || category.getDescription().length() > 90) {
            throw new IllegalArgumentException("La longitud de los campos nombre o descripcion se han excedida.");
        }

        categoryPersistencePort.saveCategory(category);

    }

    @Override
    public Category getCategory(String name) {
        return categoryPersistencePort.getCategory(name);
    }

    @Override
    public List<Category> getAllCategories(Integer page, Integer size) {
        return categoryPersistencePort.getAllCategories(page, size);
    }

    @Override
    public List<Category> getCategories(Integer page, Integer size, boolean ascending) {
        return categoryPersistencePort.getCategories(page, size, ascending);
    }

    @Override
    public Long countAllCategories() {
        return categoryPersistencePort.countAllCategories();
    }
}