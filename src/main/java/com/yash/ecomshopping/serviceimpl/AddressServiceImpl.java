package com.yash.ecomshopping.serviceimpl;

import com.yash.ecomshopping.dto.AddressDTO;
import com.yash.ecomshopping.model.Address;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.repository.AddressRepository;
import com.yash.ecomshopping.repository.UserRepository;
import com.yash.ecomshopping.service.AddressService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of AddressService.
 * Author: Bhaskar
 */
@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Address> getAll() {
        return addressRepository.findAll();
    }

    @Override
    public Address getById(Long id) {
        return addressRepository.findById(id).orElse(null);
    }

    @Override
    public Address save(Address address) {
        if (address.getUser() != null && address.getUser().getId() != null) {
            User user = userRepository.findById(address.getUser().getId()).orElse(null);
            address.setUser(user);
        }
        return addressRepository.save(address);
    }

    @Override
    public void delete(Long id) {
        addressRepository.deleteById(id);
    }

    @Override
    public List<AddressDTO> getByUserId(Long userId) {
        return addressRepository.findAll().stream()
                .filter(a -> a.getUser() != null && a.getUser().getId().equals(userId))
                .map(a -> {
                    AddressDTO dto = new AddressDTO();
                    dto.setId(a.getId());
                    dto.setLine1(a.getLine1());
                    dto.setLine2(a.getLine2());
                    dto.setCity(a.getCity());
                    dto.setState(a.getState());
                    dto.setPostalCode(a.getPostalCode());
                    dto.setCountry(a.getCountry());
                    dto.setPrimaryAddress(a.isPrimaryAddress());
                    dto.setUserId(a.getUser() != null ? a.getUser().getId() : null);
                    return dto;
                })
                .collect(Collectors.toList());
    }
}