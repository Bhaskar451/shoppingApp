package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.ReviewDTO;
import com.yash.ecomshopping.model.Review;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.service.ReviewService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ReviewController}.
 * Verifies CRUD endpoints and product-specific review retrieval.
 * Author: Bhaskar
 */
class ReviewControllerTest {

    @Mock
    private ReviewService reviewService;

    @InjectMocks
    private ReviewController reviewController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {
        Review r = new Review();
        r.setId(1L);
        r.setRating(5);
        r.setComment("Great");

        when(reviewService.getAll()).thenReturn(Collections.singletonList(r));

        ResponseEntity<List<Review>> response = reviewController.getAll();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testGetById_Found() {
        Review r = new Review();
        r.setId(2L);
        r.setRating(4);

        when(reviewService.getById(2L)).thenReturn(r);

        ResponseEntity<Review> response = reviewController.getById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(4, response.getBody().getRating());
    }

    @Test
    void testGetById_NotFound() {
        when(reviewService.getById(99L)).thenReturn(null);

        ResponseEntity<Review> response = reviewController.getById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSave() {
        Review r = new Review();
        r.setId(3L);
        r.setRating(3);
        r.setComment("Okay");

        when(reviewService.save(r)).thenReturn(r);

        ResponseEntity<Review> response = reviewController.save(r);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(3, response.getBody().getRating());
    }

    @Test
    void testDelete() {
        doNothing().when(reviewService).delete(4L);

        ResponseEntity<Void> response = reviewController.delete(4L);

        assertEquals(204, response.getStatusCodeValue());
    }

    @Test
    void testGetByProduct() {
        ReviewDTO dto = new ReviewDTO();
        dto.setId(5L);
        dto.setRating(5);
        dto.setProductId(10L);
        dto.setUserId(3L);
        dto.setCreatedAt(LocalDateTime.now());

        when(reviewService.getReviewsByProduct(10L)).thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<ReviewDTO>> response = reviewController.getByProduct(10L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals(10L, response.getBody().get(0).getProductId());
        verify(reviewService, times(1)).getReviewsByProduct(10L);
    }
}