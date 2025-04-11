package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CategoryEntity;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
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
        assertEquals("Electrónica", result.get(0).getName());
    }

    @Test
    void should_ReturnCategories_UsingCustomPaginationMethod() {
        List<CategoryEntity> categoryEntities = List.of(categoryEntity);
        Page<CategoryEntity> page = new PageImpl<>(categoryEntities);

        when(categoryRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(categoryEntityMapper.toModelList(categoryEntities)).thenReturn(List.of(category));

        Pageable pageable = PageRequest.of(0, 10);

        List<Category> result = categoryAdapter.getCategories(pageable);

        assertEquals(1, result.size());
        assertEquals("Electrónica", result.get(0).getName());
    }

    @Test
    void should_ReturnCategories_WithSortingAsc() {
        Page<CategoryEntity> page = new PageImpl<>(List.of(categoryEntity));
        when(categoryRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(categoryEntityMapper.toModel(any())).thenReturn(category);

        List<Category> result = categoryAdapter.getCategories(0, 10, true);

        assertEquals(1, result.size());
        assertEquals("Electrónica", result.get(0).getName());
    }

    @Test
    void should_ReturnCorrectCategoryCount() {
        when(categoryRepository.count()).thenReturn(5L);

        Long count = categoryAdapter.countAllCategories();

        assertEquals(5L, count);
    }
}


