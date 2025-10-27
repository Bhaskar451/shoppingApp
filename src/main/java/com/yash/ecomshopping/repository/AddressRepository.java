package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.Address;

/**
 * Repository for Address persistence.
 * Author: Bhaskar
 */
public interface AddressRepository extends JpaRepository<Address, Long> {
}