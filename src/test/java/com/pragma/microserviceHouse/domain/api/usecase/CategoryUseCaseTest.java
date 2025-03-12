package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

class CategoryUseCaseTest {


	@Mock
	private ICategoryPersistencePort categoryPersistencePort;

	private CategoryUseCase categoryUseCase;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		categoryUseCase = new CategoryUseCase(categoryPersistencePort);
	}

	@Test
	void saveCategoryTest() {
		Category category = new Category("1", "Categoria 1", "Description 1", Collections.emptyList());
		categoryUseCase.saveCategory(category);
		verify(categoryPersistencePort, times(1)).saveCategory(category);
	}
	@Test
	void getCategoriesAscendingTest() {
		int page = 0;
		int size = 5;
		boolean ascending = true;

		Pageable expectedPageable = PageRequest.of(page, size, Sort.by("name").ascending());
		List<Category> expectedCategories = Collections.singletonList(
				new Category("1", "Categoria A", "Descripción", Collections.emptyList())
		);

		when(categoryPersistencePort.getCategories(expectedPageable)).thenReturn(expectedCategories);

		List<Category> actualCategories = categoryUseCase.getCategories(page, size, ascending);

		assertEquals(expectedCategories, actualCategories);
		verify(categoryPersistencePort).getCategories(expectedPageable);
	}

	@Test
	void getCategoriesDescendingTest() {
		int page = 0;
		int size = 5;
		boolean ascending = false;

		Pageable expectedPageable = PageRequest.of(page, size, Sort.by("name").descending());
		List<Category> expectedCategories = Collections.singletonList(
				new Category("2", "Categoria B", "Otra descripción", Collections.emptyList())
		);

		when(categoryPersistencePort.getCategories(expectedPageable)).thenReturn(expectedCategories);

		List<Category> actualCategories = categoryUseCase.getCategories(page, size, ascending);

		assertEquals(expectedCategories, actualCategories);
		verify(categoryPersistencePort).getCategories(expectedPageable);
	}



	@Test
	void getCategoryTest() {
		String categoryName = "Categoria 1";
		Category expectedCategory = new Category("1", categoryName, "Description 1", Collections.emptyList());
		when(categoryPersistencePort.getCategory(categoryName)).thenReturn(expectedCategory);

		Category actualCategory = categoryUseCase.getCategory(categoryName);

		assertEquals(expectedCategory, actualCategory);
	}



	@Test
	void getAllCategoriesTest() {
		int page = 1;
		int size = 10;
		List<Category> expectedCategories = Collections.singletonList(
				new Category("1", "Categoria 1", "Description 1", Collections.emptyList()));
		when(categoryPersistencePort.getAllCategories(page, size)).thenReturn(expectedCategories);

		List<Category> actualCategories = categoryUseCase.getAllCategories(page, size);

		assertEquals(expectedCategories, actualCategories);
	}
}
