package com.yash.ecomshopping.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yash.ecomshopping.dto.CategoryDTO;
import com.yash.ecomshopping.model.Category;
import com.yash.ecomshopping.service.CategoryService;

import java.util.List;

/**
 * REST controller for managing Category-related operations.
 * Provides endpoints for CRUD and custom business logic.
 */
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private static final Logger logger = LoggerFactory.getLogger(CategoryController.class);

    @Autowired
    private CategoryService categoryService;

    /**
     * Get all categories.
     * @return List of Category entities
     */
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        logger.info("GET /api/categories - Fetching all categories");
        return ResponseEntity.ok(categoryService.getAll());
    }

    /**
     * Get category by ID.
     * @param id Category ID
     * @return Category entity
     */
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        logger.info("GET /api/categories/{} - Fetching category by ID", id);
        Category category = categoryService.getById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    /**
     * Create or update a category.
     * @param category Category entity
     * @return Saved Category
     */
    @PostMapping
    public ResponseEntity<Category> saveCategory(@RequestBody Category category) {
        logger.info("POST /api/categories - Saving category: {}", category.getName());
        return ResponseEntity.ok(categoryService.save(category));
    }

    /**
     * Delete a category by ID.
     * @param id Category ID
     * @return No content response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        logger.info("DELETE /api/categories/{} - Deleting category", id);
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Custom business logic:
     * Get categories that have more than a specified number of products.
     * @param minProductCount Minimum number of products
     * @return List of CategoryDTOs
     */
    @GetMapping("/with-products")
    public ResponseEntity<List<CategoryDTO>> getCategoriesWithMinProducts(@RequestParam int minProductCount) {
        logger.info("GET /api/categories/with-products - minProductCount={}", minProductCount);
        List<CategoryDTO> result = ((com.yash.ecomshopping.serviceimpl.CategoryServiceImpl) categoryService)
                .getCategoriesWithMinProducts(minProductCount);
        return ResponseEntity.ok(result);
    }
}
