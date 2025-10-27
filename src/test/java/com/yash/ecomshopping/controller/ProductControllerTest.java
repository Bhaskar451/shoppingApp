package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.ProductDTO;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.model.Image;
import com.yash.ecomshopping.model.Category;
import com.yash.ecomshopping.service.ProductService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ProductController}.
 * <p>
 * This class verifies the behavior of REST endpoints exposed by ProductController.
 * It uses Mockito to mock dependencies and isolate controller logic.
 * </p>
 * Author: Bhaskar
 */
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    /**
     * Initializes Mockito annotations before each test.
     */
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test for GET /api/products
     * Verifies that the controller returns a list of ProductDTOs.
     */
    @Test
    void testGetAllProducts() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setBrand("Dell");
        product.setPrice(BigDecimal.valueOf(999.99));
        product.setInventory(10);
        product.setDescription("High performance laptop");
        product.setCategory(new Category());
        product.setImages(Collections.singletonList(new Image()));

        when(productService.getAll()).thenReturn(Collections.singletonList(product));

        ResponseEntity<List<ProductDTO>> response = productController.getAllProducts();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("Laptop", response.getBody().get(0).getName());
    }

    /**
     * Test for GET /api/products/{id} when product is found.
     */
    @Test
    void testGetProductById_Found() {
        Product product = new Product();
        product.setId(2L);
        product.setName("Phone");
        product.setBrand("Samsung");
        product.setPrice(BigDecimal.valueOf(499.99));
        product.setInventory(5);
        product.setDescription("Smartphone");
        product.setCategory(new Category());
        product.setImages(Collections.singletonList(new Image()));

        when(productService.getById(2L)).thenReturn(product);

        ResponseEntity<ProductDTO> response = productController.getProductById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Phone", response.getBody().getName());
    }

    /**
     * Test for GET /api/products/{id} when product is not found.
     */
    @Test
    void testGetProductById_NotFound() {
        when(productService.getById(99L)).thenReturn(null);

        ResponseEntity<ProductDTO> response = productController.getProductById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    /**
     * Test for POST /api/products
     * Verifies that the controller saves a product and returns the DTO.
     */
    @Test
    void testSaveProduct() {
        Product product = new Product();
        product.setId(3L);
        product.setName("Tablet");
        product.setBrand("Apple");
        product.setPrice(BigDecimal.valueOf(799.99));
        product.setInventory(15);
        product.setDescription("iPad");
        product.setCategory(new Category());
        product.setImages(Collections.singletonList(new Image()));

        when(productService.save(product)).thenReturn(product);

        ResponseEntity<ProductDTO> response = productController.saveProduct(product);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Tablet", response.getBody().getName());
    }

    /**
     * Test for DELETE /api/products/{id}
     * Verifies that the controller deletes a product and returns 204.
     */
    @Test
    void testDeleteProduct() {
        doNothing().when(productService).delete(4L);

        ResponseEntity<Void> response = productController.deleteProduct(4L);

        assertEquals(204, response.getStatusCodeValue());
    }

    /**
     * Test for GET /api/products/low-inventory
     * Verifies that the controller returns filtered ProductDTOs.
     */
    @Test
    void testGetLowInventoryProducts() {
        ProductDTO dto = new ProductDTO();
        dto.setId(5L);
        dto.setName("Monitor");
        dto.setInventory(2);
        dto.setPrice(BigDecimal.valueOf(199.99));

        when(productService.getLowInventoryProductsByCategorySorted(1L, 5))
                .thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<ProductDTO>> response = productController.getLowInventoryProducts(1L, 5);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("Monitor", response.getBody().get(0).getName());
    }
}