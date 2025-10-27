package com.yash.ecomshopping.model;

import java.math.BigDecimal;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Represents a product in the inventory system.
 * Each product belongs to a category and can have multiple associated images.
 * This entity is mapped to the database using JPA annotations.
 */
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {

    // Primary key for the Product entity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the product (e.g., "Smartphone")
    private String name;

    // Brand of the product (e.g., "Samsung")
    private String brand;

    // Price of the product
    private BigDecimal price;

    // Number of units available in inventory
    private int inventory;

    // Description of the product
    private String description;

    // Reference to the category this product belongs to
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id")
    private Category category;

    // List of images associated with this product
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Image> images;

    // Getter for ID
    public Long getId() {
        return id;
    }

    // Setter for ID
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for product name
    public String getName() {
        return name;
    }

    // Setter for product name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for brand
    public String getBrand() {
        return brand;
    }

    // Setter for brand
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Getter for price
    public BigDecimal getPrice() {
        return price;
    }

    // Setter for price
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    // Getter for inventory count
    public int getInventory() {
        return inventory;
    }

    // Setter for inventory count
    public void setInventory(int inventory) {
        this.inventory = inventory;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Setter for description
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter for associated category
    public Category getCategory() {
        return category;
    }

    // Setter for associated category
    public void setCategory(Category category) {
        this.category = category;
    }

    // Getter for associated images
    public List<Image> getImages() {
        return images;
    }

    // Setter for associated images
    public void setImages(List<Image> images) {
        this.images = images;
    }
}
