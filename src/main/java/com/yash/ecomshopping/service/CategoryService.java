package com.yash.ecomshopping.service;

import java.util.List;

import com.yash.ecomshopping.dto.CategoryDTO;
import com.yash.ecomshopping.model.Category;

/**
 * Service interface for managing Category entities.
 * Defines CRUD operations and custom business logic to be implemented by the service layer.
 */
public interface CategoryService {

    /**
     * Retrieve all categories from the database.
     * @return List of Category entities
     */
    List<Category> getAll();

    /**
     * Retrieve a single category by its ID.
     * @param id Category ID
     * @return Category entity
     */
    Category getById(Long id);

    /**
     * Save a new category or update an existing one.
     * @param category Category entity
     * @return Saved Category entity
     */
    Category save(Category category);

    /**
     * Delete a category by its ID.
     * @param id Category ID
     */
    void delete(Long id);

    /**
     * Custom business logic:
     * Retrieve categories that have more than a specified number of products.
     * Each result includes product names and count in a DTO.
     *
     * @param minProductCount Minimum number of products required
     * @return List of CategoryDTOs
     */
    List<CategoryDTO> getCategoriesWithMinProducts(int minProductCount);
}
