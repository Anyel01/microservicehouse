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

        category = new Category("1", "Electrónica", "Productos electrónicos");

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
    void should_SaveCategory_EvenIfAlreadyExists() {
        Category category = new Category("1", "Hogar", "Cosas del hogar");
        CategoryEntity categoryEntity = new CategoryEntity(1L, "Hogar", "Cosas del hogar");

        when(categoryEntityMapper.toEntity(category)).thenReturn(categoryEntity);

        categoryAdapter.saveCategory(category);

        verify(categoryRepository).save(categoryEntity);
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
    void should_ReturnEmptyList_WhenNoCategoriesInPagination() {
        int page = 0;
        int size = 10;
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());

        when(categoryRepository.findAll(pageable)).thenReturn(Page.empty());

        List<Category> result = categoryAdapter.getAllCategories(page, size);

        assertTrue(result.isEmpty());
    }


    @Test
    void should_GetCategories_WithCustomPaginationAndSorting() {
        int page = 0;
        int size = 5;
        boolean ascending = true;
        Sort sort = Sort.by("name").ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        CategoryEntity categoryEntity = new CategoryEntity(1L, "Tecnología", "Artículos tecnológicos");
        Category category = new Category("1", "Tecnología", "Artículos tecnológicos");

        Page<CategoryEntity> categoryPage = new PageImpl<>(List.of(categoryEntity));

        when(categoryRepository.findAll(pageable)).thenReturn(categoryPage);
        when(categoryEntityMapper.toModel(categoryEntity)).thenReturn(category);

        List<Category> result = categoryAdapter.getCategories(page, size, ascending);

        assertEquals(1, result.size());
        assertEquals("Tecnología", result.get(0).getName());
    }

}

