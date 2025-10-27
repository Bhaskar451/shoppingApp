package com.yash.ecomshopping.dto;

import java.util.List;

/**
 * Data Transfer Object for Category.
 * Includes category details and associated product names.
 */
public class CategoryDTO {

    private Long id;
    private String name;
    private int productCount;
    private List<String> productNames;

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProductCount() {
        return productCount;
    }

    public void setProductCount(int productCount) {
        this.productCount = productCount;
    }

    public List<String> getProductNames() {
        return productNames;
    }

    public void setProductNames(List<String> productNames) {
        this.productNames = productNames;
    }
}
