package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CategoryEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.CategoryAlreadyExistsException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper.ICategoryEntityMapper;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.repository.ICategoryRepository;
import com.pragma.microserviceHouse.domain.model.Category;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoryAdapterTest {

    @Mock
    private ICategoryRepository categoryRepository;

    @Mock
    private ICategoryEntityMapper categoryEntityMapper;

    @InjectMocks
    private CategoryAdapter categoryAdapter;

    private Category category;
    private CategoryEntity categoryEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Usar el constructor correcto con 3 parámetros y un String como id
        category = new Category("1", "Electrónica", "Productos electrónicos");

        // Crear manualmente la entidad (si no usas Lombok con @Builder, hazlo así)
        categoryEntity = new CategoryEntity();
        categoryEntity.setId(1L);
        categoryEntity.setName("Electrónica");
        categoryEntity.setDescription("Productos electrónicos");
    }



    @Test
    void should_SaveCategorySuccessfully() {
        when(categoryRepository.findByName(category.getName())).thenReturn(Optional.empty());
        when(categoryEntityMapper.toEntity(category)).thenReturn(categoryEntity);

        categoryAdapter.saveCategory(category);

        verify(categoryRepository).save(categoryEntity);
    }

    @Test
    void should_ThrowException_WhenCategoryAlreadyExists() {
        when(categoryRepository.findByName(category.getName())).thenReturn(Optional.of(categoryEntity));

        assertThrows(CategoryAlreadyExistsException.class, () -> categoryAdapter.saveCategory(category));
    }

    @Test
    void should_ThrowException_WhenDescriptionIsNull() {
        category.setDescription(null);
        when(categoryRepository.findByName(category.getName())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> categoryAdapter.saveCategory(category));
    }

    @Test
    void should_ThrowException_WhenNameTooLong() {
        category.setName("A".repeat(51));
        when(categoryRepository.findByName(category.getName())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> categoryAdapter.saveCategory(category));
    }

    @Test
    void should_ThrowException_WhenDescriptionTooLong() {
        category.setDescription("D".repeat(91));
        when(categoryRepository.findByName(category.getName())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> categoryAdapter.saveCategory(category));
    }

    @Test
    void should_ReturnTrue_WhenCategoryExistsById() {
        when(categoryRepository.existsById(1L)).thenReturn(true);

        assertTrue(categoryAdapter.existsById(1L));
    }

    @Test
    void should_ReturnCategoryByName() {
        when(categoryRepository.findByName("Electrónica")).thenReturn(Optional.of(categoryEntity));
        when(categoryEntityMapper.toModel(categoryEntity)).thenReturn(category);

        Category result = categoryAdapter.getCategory("Electrónica");

        assertEquals(category, result);
    }

    @Test
    void should_ThrowException_WhenCategoryNotFoundByName() {
        when(categoryRepository.findByName("NoExiste")).thenReturn(Optional.empty());

        assertThrows(ElementNotFoundException.class, () -> categoryAdapter.getCategory("NoExiste"));
    }

    @Test
    void should_ReturnAllCategories_WithPagination() {
        List<CategoryEntity> categoryEntities = List.of(categoryEntity);
        Page<CategoryEntity> categoryPage = new PageImpl<>(categoryEntities);

        when(categoryRepository.findAll(any(Pageable.class))).thenReturn(categoryPage);
        when(categoryEntityMapper.toModelList(categoryEntities)).thenReturn(List.of(category));

        List<Category> result = categoryAdapter.getAllCategories(0, 10);

        assertEquals(1, result.size());
        assertEquals(category.getName(), result.get(0).getName());
    }

    @Test
    void should_ThrowNoDataFound_WhenNoCategoriesInPagination() {
        Page<CategoryEntity> emptyPage = new PageImpl<>(Collections.emptyList());

        when(categoryRepository.findAll(any(Pageable.class))).thenReturn(emptyPage);

        assertThrows(NoDataFoundException.class, () -> categoryAdapter.getAllCategories(0, 10));
    }

    @Test
    void should_GetCategories_WithCustomPaginationAndSorting() {
        List<CategoryEntity> entityList = List.of(categoryEntity);
        Page<CategoryEntity> page = new PageImpl<>(entityList);

        when(categoryRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(categoryEntityMapper.toModelList(entityList)).thenReturn(List.of(category));

        List<Category> result = categoryAdapter.getCategories(0, 10, true);

        assertEquals(1, result.size());
    }
}
