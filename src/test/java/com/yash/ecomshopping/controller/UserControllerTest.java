package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.UserDTO;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.service.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link UserController}.
 * Verifies CRUD endpoints and DTO listing behavior.
 * Author: Bhaskar
 */
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllUsers() {
        UserDTO dto = new UserDTO();
        dto.setId(1L);
        dto.setUsername("john");
        dto.setEmail("john@example.com");
        dto.setRole("CUSTOMER");

        when(userService.getAllUserDTOs()).thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<UserDTO>> response = userController.getAllUsers();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("john", response.getBody().get(0).getUsername());
        verify(userService, times(1)).getAllUserDTOs();
    }

    @Test
    void testGetUserById_Found() {
        User u = new User();
        u.setId(2L);
        u.setUsername("alice");

        when(userService.getById(2L)).thenReturn(u);

        ResponseEntity<User> response = userController.getUserById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("alice", response.getBody().getUsername());
        verify(userService, times(1)).getById(2L);
    }

    @Test
    void testGetUserById_NotFound() {
        when(userService.getById(99L)).thenReturn(null);

        ResponseEntity<User> response = userController.getUserById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSaveUser() {
        User u = new User();
        u.setId(3L);
        u.setUsername("bob");

        when(userService.save(u)).thenReturn(u);

        ResponseEntity<User> response = userController.saveUser(u);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("bob", response.getBody().getUsername());
        verify(userService, times(1)).save(u);
    }

    @Test
    void testDeleteUser() {
        doNothing().when(userService).delete(4L);

        ResponseEntity<Void> response = userController.deleteUser(4L);

        assertEquals(204, response.getStatusCodeValue());
        verify(userService, times(1)).delete(4L);
    }
}