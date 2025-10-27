package com.yash.ecomshopping.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.yash.ecomshopping.dto.ImageDTO;
import com.yash.ecomshopping.model.Image;

/**
 * Service interface for managing image-related operations.
 * Provides methods for uploading, downloading, and filtering product images.
 */
public interface ImageService {

    /**
     * Uploads an image file and associates it with a specific product.
     *
     * @param file Multipart image file
     * @param productId ID of the product to associate with
     * @return Saved Image entity
     */
    Image uploadImage(MultipartFile file, Long productId);

    /**
     * Downloads the binary data of an image by its ID.
     *
     * @param imageId ID of the image to download
     * @return Byte array of image data
     */
    byte[] downloadImage(Long imageId);

    /**
     * Business logic:
     * Retrieves all images of a specific file type and returns metadata as DTOs.
     *
     * @param fileType MIME type to filter by (e.g., "image/png")
     * @return List of ImageDTOs
     */
    List<ImageDTO> getImagesByFileType(String fileType);

    // Uncomment if needed for full CRUD support:
    // List<Image> getAll();
    // Image getById(Long id);
    // Image save(Image image);
    // void delete(Long id);
}
