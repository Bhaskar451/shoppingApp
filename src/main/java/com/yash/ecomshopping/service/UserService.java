package com.yash.ecomshopping.service;

import com.yash.ecomshopping.dto.UserDTO;
import com.yash.ecomshopping.model.User;

import java.util.List;

/**
 * Service for managing users.
 * Author: Bhaskar
 */
public interface UserService {
    List<User> getAll();
    User getById(Long id);
    User save(User user);
    void delete(Long id);
    List<UserDTO> getAllUserDTOs();
}