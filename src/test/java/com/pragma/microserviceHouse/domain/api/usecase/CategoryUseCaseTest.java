package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.microserviceHouse.domain.exception.CategoryAlreadyExistsException;
import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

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
	void saveCategory_ShouldSave_WhenValidAndDoesNotExist() {
		Category category = new Category("1", "Categoria 1", "Descripción 1", Collections.emptyList());

		when(categoryPersistencePort.getCategory(category.getName()))
				.thenThrow(ElementNotFoundException.class);

		categoryUseCase.saveCategory(category);

		verify(categoryPersistencePort).saveCategory(category);
	}

	@Test
	void saveCategory_ShouldThrow_WhenCategoryAlreadyExists() {
		Category category = new Category("1", "Categoria 1", "Descripción 1", Collections.emptyList());

		when(categoryPersistencePort.getCategory(category.getName())).thenReturn(category);

		assertThrows(CategoryAlreadyExistsException.class, () -> categoryUseCase.saveCategory(category));
		verify(categoryPersistencePort, never()).saveCategory(any());
	}

	@Test
	void saveCategory_ShouldThrow_WhenFieldsAreEmpty() {
		Category category = new Category("1", "", "", Collections.emptyList());

		when(categoryPersistencePort.getCategory(category.getName()))
				.thenThrow(ElementNotFoundException.class);

		assertThrows(IllegalArgumentException.class, () -> categoryUseCase.saveCategory(category));
		verify(categoryPersistencePort, never()).saveCategory(any());
	}

	@Test
	void saveCategory_ShouldThrow_WhenFieldsExceedLengthLimits() {
		String longName = "A".repeat(101);
		String longDescription = "B".repeat(256);
		Category category = new Category("1", longName, longDescription, Collections.emptyList());

		when(categoryPersistencePort.getCategory(category.getName()))
				.thenThrow(ElementNotFoundException.class);

		assertThrows(IllegalArgumentException.class, () -> categoryUseCase.saveCategory(category));
		verify(categoryPersistencePort, never()).saveCategory(any());
	}

	@Test
	void getCategory_ShouldReturnCategory_WhenFound() {
		String name = "Categoria 1";
		Category expected = new Category("1", name, "Descripción", Collections.emptyList());

		when(categoryPersistencePort.getCategory(name)).thenReturn(expected);

		Category result = categoryUseCase.getCategory(name);

		assertEquals(expected, result);
	}

	@Test
	void getAllCategories_ShouldReturnList_WhenNotEmpty() {
		List<Category> expected = List.of(new Category("1", "Cat A", "Desc", Collections.emptyList()));

		when(categoryPersistencePort.getAllCategories(0, 5)).thenReturn(expected);

		List<Category> result = categoryUseCase.getAllCategories(0, 5);

		assertEquals(expected, result);
	}

	@Test
	void getAllCategories_ShouldThrow_WhenEmpty() {
		when(categoryPersistencePort.getAllCategories(0, 5)).thenReturn(Collections.emptyList());

		assertThrows(NoDataFoundException.class, () -> categoryUseCase.getAllCategories(0, 5));
	}

	@Test
	void getCategoriesByName_ShouldReturnSingleResult_WhenNameIsProvided() {
		String name = "Cat A";
		Category expected = new Category("1", name, "Desc", Collections.emptyList());

		when(categoryPersistencePort.getCategory(name)).thenReturn(expected);

		List<Category> result = categoryUseCase.getCategories(0, 5, true, name);

		assertEquals(1, result.size());
		assertEquals(expected, result.get(0));
	}

	@Test
	void getCategories_ShouldReturnSortedList_WhenNameIsNull() {
		List<Category> expected = List.of(new Category("1", "Cat A", "Desc", Collections.emptyList()));

		when(categoryPersistencePort.getCategories(0, 5, true)).thenReturn(expected);

		List<Category> result = categoryUseCase.getCategories(0, 5, true, null);

		assertEquals(expected, result);
	}

	@Test
	void getCategories_ShouldThrow_WhenNameIsNullAndListEmpty() {
		when(categoryPersistencePort.getCategories(0, 5, true)).thenReturn(Collections.emptyList());

		assertThrows(NoDataFoundException.class, () -> categoryUseCase.getCategories(0, 5, true, null));
	}

	@Test
	void countAllCategories_ShouldReturnCorrectCount() {
		when(categoryPersistencePort.countAllCategories()).thenReturn(15L);

		Long result = categoryUseCase.countAllCategories();

		assertEquals(15L, result);
	}
}
