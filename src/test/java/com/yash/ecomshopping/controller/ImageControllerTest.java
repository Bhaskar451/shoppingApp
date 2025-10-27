package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.ImageDTO;
import com.yash.ecomshopping.model.Image;
import com.yash.ecomshopping.service.ImageService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ImageController}.
 * <p>
 * Uses Mockito to mock ImageService and validate controller endpoints:
 * - upload image for a product
 * - download image binary data
 * - filter images by file type
 * </p>
 * Author: Bhaskar
 */
class ImageControllerTest {

    /**
     * Mocked ImageService to isolate controller behavior.
     */
    @Mock
    private ImageService imageService;

    /**
     * The controller under test with mocked dependencies injected.
     */
    @InjectMocks
    private ImageController imageController;

    /**
     * Initialize Mockito annotations before each test.
     */
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test: POST /images/upload/{productId}
     * <p>
     * Verifies that the controller returns the saved Image entity when a file is uploaded.
     * Uses MockMultipartFile to simulate file upload payload.
     * </p>
     */
    @Test
    void testUploadImage() throws Exception {
        // Prepare a mock multipart file
        MultipartFile file = new MockMultipartFile("file", "test.jpg", "image/jpeg", "dummy-image-bytes".getBytes());

        // Prepare expected Image returned by service
        Image saved = new Image();
        saved.setId(1L);
        saved.setFileName("test.jpg");
        saved.setFileType("image/jpeg");
        saved.setDownloadUrl("http://example.com/download/1");

        // Mock service behavior
        when(imageService.uploadImage(file, 10L)).thenReturn(saved);

        // Call controller
        ResponseEntity<Image> response = imageController.uploadImage(file, 10L);

        // Assertions
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(saved.getId(), response.getBody().getId());
        assertEquals("test.jpg", response.getBody().getFileName());
        verify(imageService, times(1)).uploadImage(file, 10L);
    }

    /**
     * Test: GET /images/{id}
     * <p>
     * Verifies that the controller returns image binary data with correct headers set by service.
     * </p>
     */
    @Test
    void testDownloadImage() {
        // Prepare binary data to be returned by service
        byte[] data = "binary-image-data".getBytes();

        // Mock service behavior
        when(imageService.downloadImage(2L)).thenReturn(data);

        // Call controller
        ResponseEntity<byte[]> response = imageController.downloadImage(2L);

        // Assertions
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertArrayEquals(data, response.getBody());
        // The controller sets image/jpeg as content type in headers; verify response headers exist
        assertTrue(response.getHeaders().getContentType().toString().contains("image"));
        verify(imageService, times(1)).downloadImage(2L);
    }

    /**
     * Test: GET /images/filter
     * <p>
     * Verifies that the controller returns a list of ImageDTO when filtering by file type.
     * </p>
     */
    @Test
    void testGetImagesByFileType() {
        ImageDTO dto = new ImageDTO();
        dto.setId(3L);
        dto.setFileName("icon.png");
        dto.setFileType("image/png");
        dto.setDownloadUrl("http://example.com/download/3");
        dto.setProductId(5L);

        when(imageService.getImagesByFileType("image/png")).thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<ImageDTO>> response = imageController.getImagesByFileType("image/png");

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("icon.png", response.getBody().get(0).getFileName());
        verify(imageService, times(1)).getImagesByFileType("image/png");
    }
}