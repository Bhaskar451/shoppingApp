package com.yash.ecomshopping.controller;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.ResponseEntity;

import com.yash.ecomshopping.controller.CategoryController;
import com.yash.ecomshopping.dto.CategoryDTO;
import com.yash.ecomshopping.model.Category;
import com.yash.ecomshopping.service.CategoryService;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoryControllerTest {

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private CategoryController categoryController;

    public CategoryControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllCategories() {
        Category cat1 = new Category();
        cat1.setId(1L);
        cat1.setName("Electronics");

        when(categoryService.getAll()).thenReturn(Collections.singletonList(cat1));

        ResponseEntity<List<Category>> response = categoryController.getAllCategories();
        assertEquals(1, response.getBody().size());
        assertEquals("Electronics", response.getBody().get(0).getName());
    }

    @Test
    void testGetCategoryById_Found() {
        Category cat = new Category();
        cat.setId(2L);
        cat.setName("Books");

        when(categoryService.getById(2L)).thenReturn(cat);

        ResponseEntity<Category> response = categoryController.getCategoryById(2L);
        assertEquals("Books", response.getBody().getName());
    }

    @Test
    void testGetCategoryById_NotFound() {
        when(categoryService.getById(99L)).thenReturn(null);

        ResponseEntity<Category> response = categoryController.getCategoryById(99L);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSaveCategory() {
        Category cat = new Category();
        cat.setId(3L);
        cat.setName("Toys");

        when(categoryService.save(cat)).thenReturn(cat);

        ResponseEntity<Category> response = categoryController.saveCategory(cat);
        assertEquals("Toys", response.getBody().getName());
    }

    @Test
    void testDeleteCategory() {
        doNothing().when(categoryService).delete(4L);

        ResponseEntity<Void> response = categoryController.deleteCategory(4L);
        assertEquals(204, response.getStatusCodeValue());
    }

    @Test
    void testGetCategoriesWithMinProducts() {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(5L);
        dto.setName("Sports");
        dto.setProductCount(3);
        dto.setProductNames(Arrays.asList("Ball", "Bat", "Gloves"));

        when(((com.yash.ecomshopping.serviceimpl.CategoryServiceImpl) categoryService)
                .getCategoriesWithMinProducts(2)).thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<CategoryDTO>> response = categoryController.getCategoriesWithMinProducts(2);
        assertEquals(1, response.getBody().size());
        assertEquals("Sports", response.getBody().get(0).getName());
    }
}
