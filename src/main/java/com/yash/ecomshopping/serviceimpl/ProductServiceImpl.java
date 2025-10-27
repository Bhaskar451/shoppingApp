package com.yash.ecomshopping.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yash.ecomshopping.dto.ProductDTO;
import com.yash.ecomshopping.model.Image;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.repository.ProductRepository;
import com.yash.ecomshopping.service.ProductService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of ProductService.
 * Handles business logic for managing products and building DTOs manually.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    private ProductRepository productRepository;

    // Fetches all products from the database
    @Override
    public List<Product> getAll() {
        logger.info("Fetching all products");
        return productRepository.findAll();
    }

    // Fetches a product by its ID
    @Override
    public Product getById(Long id) {
        logger.info("Fetching product with ID: {}", id);
        return productRepository.findById(id).orElse(null);
    }

    // Saves a new product or updates an existing one
    @Override
    public Product save(Product product) {
        logger.info("Saving product: {}", product.getName());
        return productRepository.save(product);
    }

    // Deletes a product by its ID
    @Override
    public void delete(Long id) {
        logger.info("Deleting product with ID: {}", id);
        productRepository.deleteById(id);
    }

    /**
     * Custom business logic:
     * Returns products in a given category with inventory below a threshold,
     * sorted by price, and converted to ProductDTO manually.
     */
    @Override
    public List<ProductDTO> getLowInventoryProductsByCategorySorted(Long categoryId, int threshold) {
        logger.info("Filtering products in category {} with inventory below {}", categoryId, threshold);

        return productRepository.findAll().stream()
            .filter(p -> p.getCategory() != null && p.getCategory().getId().equals(categoryId))
            .filter(p -> p.getInventory() < threshold)
            .sorted((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()))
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
    }
}
