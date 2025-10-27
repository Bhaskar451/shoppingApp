package com.yash.ecomshopping.service;

import com.yash.ecomshopping.dto.AddressDTO;
import com.yash.ecomshopping.model.Address;

import java.util.List;

/**
 * Service for managing addresses.
 * Author: Bhaskar
 */
public interface AddressService {
    List<Address> getAll();
    Address getById(Long id);
    Address save(Address address);
    void delete(Long id);
    List<AddressDTO> getByUserId(Long userId);
}