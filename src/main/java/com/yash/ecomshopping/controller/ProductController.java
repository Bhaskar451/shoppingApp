package com.yash.ecomshopping.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yash.ecomshopping.dto.ProductDTO;
import com.yash.ecomshopping.model.Image;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.service.ProductService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for managing Product-related operations.
 * Provides endpoints for CRUD and custom business logic.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    /**
     * Get all products.
     * @return List of ProductDTOs
     */
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        logger.info("GET /api/products - Fetching all products");

        List<ProductDTO> products = productService.getAll().stream()
                .map(product -> {
                    ProductDTO dto = new ProductDTO();
                    dto.setId(product.getId());
                    dto.setName(product.getName());
                    dto.setBrand(product.getBrand());
                    dto.setPrice(product.getPrice());
                    dto.setInventory(product.getInventory());
                    dto.setDescription(product.getDescription());

                    if (product.getCategory() != null) {
                        dto.setCategoryId(product.getCategory().getId());
                    }

                    if (product.getImages() != null) {
                        dto.setImageUrls(product.getImages().stream()
                                .map(Image::getDownloadUrl)
                                .collect(Collectors.toList()));
                    }

                    return dto;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(products);
    }

    /**
     * Get product by ID.
     * @param id Product ID
     * @return ProductDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        logger.info("GET /api/products/{} - Fetching product by ID", id);
        Product product = productService.getById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setBrand(product.getBrand());
        dto.setPrice(product.getPrice());
        dto.setInventory(product.getInventory());
        dto.setDescription(product.getDescription());

        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
        }

        if (product.getImages() != null) {
            dto.setImageUrls(product.getImages().stream()
                    .map(Image::getDownloadUrl)
                    .collect(Collectors.toList()));
        }

        return ResponseEntity.ok(dto);
    }

    /**
     * Create or update a product.
     * @param product Product entity
     * @return Saved ProductDTO
     */
    @PostMapping
    public ResponseEntity<ProductDTO> saveProduct(@RequestBody Product product) {
        logger.info("POST /api/products - Saving product: {}", product.getName());
        Product savedProduct = productService.save(product);

        ProductDTO dto = new ProductDTO();
        dto.setId(savedProduct.getId());
        dto.setName(savedProduct.getName());
        dto.setBrand(savedProduct.getBrand());
        dto.setPrice(savedProduct.getPrice());
        dto.setInventory(savedProduct.getInventory());
        dto.setDescription(savedProduct.getDescription());

        if (savedProduct.getCategory() != null) {
            dto.setCategoryId(savedProduct.getCategory().getId());
        }

        if (savedProduct.getImages() != null) {
            dto.setImageUrls(savedProduct.getImages().stream()
                    .map(Image::getDownloadUrl)
                    .collect(Collectors.toList()));
        }

        return ResponseEntity.ok(dto);
    }

    /**
     * Delete a product by ID.
     * @param id Product ID
     * @return No content response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        logger.info("DELETE /api/products/{} - Deleting product", id);
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Custom business logic: Get products in a category with low inventory, sorted by price.
     * @param categoryId Category ID
     * @param threshold Inventory threshold
     * @return Filtered and sorted list of ProductDTOs
     */
    @GetMapping("/low-inventory")
    public ResponseEntity<List<ProductDTO>> getLowInventoryProducts(
            @RequestParam Long categoryId,
            @RequestParam int threshold) {
        logger.info("GET /api/products/low-inventory - categoryId={}, threshold={}", categoryId, threshold);
        List<ProductDTO> result = productService.getLowInventoryProductsByCategorySorted(categoryId, threshold);
        return ResponseEntity.ok(result);
    }
}
