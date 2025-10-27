package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.AddressDTO;
import com.yash.ecomshopping.model.Address;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.service.AddressService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link AddressController}.
 * Verifies CRUD endpoints and user-specific address retrieval.
 * Author: Bhaskar
 */
class AddressControllerTest {

    @Mock
    private AddressService addressService;

    @InjectMocks
    private AddressController addressController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllAddresses() {
        Address a = new Address();
        a.setId(1L);
        a.setLine1("Line 1");

        when(addressService.getAll()).thenReturn(Collections.singletonList(a));

        ResponseEntity<List<Address>> response = addressController.getAllAddresses();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("Line 1", response.getBody().get(0).getLine1());
    }

    @Test
    void testGetAddressById_Found() {
        Address a = new Address();
        a.setId(2L);
        a.setCity("Pune");

        when(addressService.getById(2L)).thenReturn(a);

        ResponseEntity<Address> response = addressController.getAddressById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Pune", response.getBody().getCity());
    }

    @Test
    void testGetAddressById_NotFound() {
        when(addressService.getById(99L)).thenReturn(null);

        ResponseEntity<Address> response = addressController.getAddressById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSaveAddress() {
        Address a = new Address();
        a.setId(3L);
        a.setLine1("Addr");

        when(addressService.save(a)).thenReturn(a);

        ResponseEntity<Address> response = addressController.saveAddress(a);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Addr", response.getBody().getLine1());
    }

    @Test
    void testDeleteAddress() {
        doNothing().when(addressService).delete(4L);

        ResponseEntity<Void> response = addressController.deleteAddress(4L);

        assertEquals(204, response.getStatusCodeValue());
    }

    @Test
    void testGetAddressesByUser() {
        AddressDTO dto = new AddressDTO();
        dto.setId(5L);
        dto.setLine1("User Addr");
        dto.setUserId(10L);

        when(addressService.getByUserId(10L)).thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<AddressDTO>> response = addressController.getAddressesByUser(10L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("User Addr", response.getBody().get(0).getLine1());
        verify(addressService, times(1)).getByUserId(10L);
    }
}