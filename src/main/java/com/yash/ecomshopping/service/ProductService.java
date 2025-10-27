package com.yash.ecomshopping.service;

import java.util.List;

import com.yash.ecomshopping.dto.ProductDTO;
import com.yash.ecomshopping.model.Product;

/**
 * Service interface for managing Product entities.
 * Defines CRUD operations and custom business logic to be implemented by the service layer.
 */
public interface ProductService {

    // Retrieves all products from the database
    List<Product> getAll();

    // Retrieves a product by its unique ID
    Product getById(Long id);

    // Saves a new product or updates an existing one
    Product save(Product product);

    // Deletes a product by its ID
    void delete(Long id);

    /**
     * Retrieves products in a given category with inventory below a specified threshold.
     * Results are sorted by price and returned as DTOs.
     *
     * @param categoryId ID of the category to filter by
     * @param threshold Inventory threshold
     * @return List of filtered and sorted ProductDTOs
     */
    List<ProductDTO> getLowInventoryProductsByCategorySorted(Long categoryId, int threshold);
}
