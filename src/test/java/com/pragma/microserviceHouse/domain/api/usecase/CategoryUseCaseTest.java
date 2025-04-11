package com.pragma.microserviceHouse.domain.api.usecase;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.microserviceHouse.domain.exception.CategoryAlreadyExistsException;
import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.spi.ICategoryPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.awt.print.Pageable;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryUseCaseTest {

	@Mock
	private ICategoryPersistencePort categoryPersistencePort;

	@InjectMocks
	private CategoryUseCase categoryUseCase;

	@Test
	void shouldThrowExceptionWhenCategoryAlreadyExists() {
		Category category = new Category("1", "Name", "Description");

		Mockito.when(categoryPersistencePort.getCategory("Name"))
				.thenReturn(category);

		assertThrows(CategoryAlreadyExistsException.class, () -> categoryUseCase.saveCategory(category));
	}

	@Test
	void shouldThrowExceptionWhenFieldsAreEmpty() {
		Category category = new Category(null, "", "");

		Mockito.doThrow(ElementNotFoundException.class).when(categoryPersistencePort).getCategory("");

		assertThrows(IllegalArgumentException.class, () -> categoryUseCase.saveCategory(category));
	}

	@Test
	void shouldThrowExceptionWhenFieldLengthExceeded() {
		String longName = "a".repeat(101);
		String longDesc = "b".repeat(301);
		Category category = new Category(null, longName, longDesc);

		Mockito.doThrow(ElementNotFoundException.class).when(categoryPersistencePort).getCategory(longName);

		assertThrows(IllegalArgumentException.class, () -> categoryUseCase.saveCategory(category));
	}

	@Test
	void shouldSaveValidCategory() {
		Category category = new Category(null, "Valid", "Valid description");

		Mockito.doThrow(ElementNotFoundException.class).when(categoryPersistencePort).getCategory("Valid");

		categoryUseCase.saveCategory(category);

		Mockito.verify(categoryPersistencePort).saveCategory(category);
	}

	@Test
	void shouldThrowNoDataFoundExceptionWhenNoCategories() {
		Mockito.when(categoryPersistencePort.getAllCategories(0, 10)).thenReturn(Collections.emptyList());

		assertThrows(NoDataFoundException.class, () -> categoryUseCase.getAllCategories(0, 10));
	}

	@Test
	void shouldReturnAllCategories() {
		List<Category> list = List.of(new Category("1", "Cat", "Desc"));
		Category category = new Category("1", "Cat", "Desc");
		Mockito.when(categoryPersistencePort.getAllCategories(0, 10)).thenReturn(list);

		List<Category> result = categoryUseCase.getAllCategories(0, 10);

		assertEquals(1, result.size());
	}

	@Test
	void shouldGetCategoryByName() {
		Category category = new Category("1", "Cat", "Desc");
		Mockito.when(categoryPersistencePort.getCategory("Cat")).thenReturn(category);

		Category result = categoryUseCase.getCategory("Cat");

		assertEquals("Cat", result.getName());
	}

	@Test
	void shouldReturnSingleCategoryWhenNameProvided() {
		Category category = new Category("1", "Cat", "Desc");
		Mockito.when(categoryPersistencePort.getCategory("Cat")).thenReturn(category);

		List<Category> result = categoryUseCase.getCategories(0, 10, true, "Cat");

		assertEquals(1, result.size());
		assertEquals("Cat", result.get(0).getName());
	}

	@Test
	void shouldThrowNoDataFoundWhenListIsEmpty() {
		Mockito.when(categoryPersistencePort.getCategories(0, 10, true)).thenReturn(Collections.emptyList());

		assertThrows(NoDataFoundException.class, () -> categoryUseCase.getCategories(0, 10, true, null));
	}

	@Test
	void shouldReturnCategoryCount() {
		Mockito.when(categoryPersistencePort.countAllCategories()).thenReturn(5L);

		long count = categoryUseCase.countAllCategories();

		assertEquals(5L, count);
	}
}
