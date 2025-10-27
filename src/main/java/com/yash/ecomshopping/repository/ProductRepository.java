package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yash.ecomshopping.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>
{

}
