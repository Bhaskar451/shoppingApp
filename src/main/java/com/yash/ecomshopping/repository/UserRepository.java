package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.User;

/**
 * Repository for User persistence.
 * Author: Bhaskar
 */
public interface UserRepository extends JpaRepository<User, Long> {
}