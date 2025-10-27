package com.yash.ecomshopping.model;

import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Represents a product category in the system.
 * Each category can contain multiple products.
 * This entity is mapped to the database using JPA annotations.
 */
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Category {

    // Primary key for the Category entity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the category (e.g., Electronics, Clothing)
    private String name;

    // List of products associated with this category
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;

    // Getter for ID
    public Long getId() {
        return id;
    }

    // Setter for ID
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for category name
    public String getName() {
        return name;
    }

    // Setter for category name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for associated products
    public List<Product> getProducts() {
        return products;
    }

    // Setter for associated products
    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
