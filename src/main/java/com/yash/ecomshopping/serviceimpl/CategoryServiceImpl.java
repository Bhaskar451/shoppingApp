package com.yash.ecomshopping.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yash.ecomshopping.dto.CategoryDTO;
import com.yash.ecomshopping.model.Category;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.repository.CategoryRepository;
import com.yash.ecomshopping.service.CategoryService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of CategoryService.
 * Handles business logic for managing categories and transforming them into DTOs.
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    private static final Logger logger = LoggerFactory.getLogger(CategoryServiceImpl.class);

    @Autowired
    private CategoryRepository categoryRepository;

    /**
     * Retrieves all categories from the database.
     */
    @Override
    public List<Category> getAll() {
        logger.info("Fetching all categories");
        return categoryRepository.findAll();
    }

    /**
     * Retrieves a category by its ID.
     */
    @Override
    public Category getById(Long id) {
        logger.info("Fetching category with ID: {}", id);
        return categoryRepository.findById(id).orElse(null);
    }

    /**
     * Saves a new category or updates an existing one.
     */
    @Override
    public Category save(Category category) {
        logger.info("Saving category: {}", category.getName());
        return categoryRepository.save(category);
    }

    /**
     * Deletes a category by its ID.
     */
    @Override
    public void delete(Long id) {
        logger.info("Deleting category with ID: {}", id);
        categoryRepository.deleteById(id);
    }

    /**
     * Complex business logic:
     * Returns categories that have more than a specified number of products.
     * Each result includes product names and count in a DTO.
     *
     * @param minProductCount Minimum number of products required
     * @return List of CategoryDTOs
     */
    @Override
    public List<CategoryDTO> getCategoriesWithMinProducts(int minProductCount) {
        logger.info("Fetching categories with more than {} products", minProductCount);

        return categoryRepository.findAll().stream()
                .filter(category -> category.getProducts() != null && category.getProducts().size() > minProductCount)
                .map(category -> {
                    CategoryDTO dto = new CategoryDTO();
                    dto.setId(category.getId());
                    dto.setName(category.getName());
                    dto.setProductCount(category.getProducts().size());
                    dto.setProductNames(category.getProducts().stream()
                            .map(Product::getName)
                            .collect(Collectors.toList()));
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
