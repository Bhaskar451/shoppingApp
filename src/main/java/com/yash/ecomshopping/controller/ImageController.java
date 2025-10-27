package com.yash.ecomshopping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.yash.ecomshopping.dto.ImageDTO;
import com.yash.ecomshopping.model.Image;
import com.yash.ecomshopping.service.ImageService;

import java.util.List;

/**
 * REST controller for managing image-related operations.
 * Provides endpoints for uploading, downloading, and filtering images.
 */
@RestController
@RequestMapping("/images")
public class ImageController {

    @Autowired
    private ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    /**
     * Uploads an image and associates it with a product.
     */
    @PostMapping("/upload/{productId}")
    public ResponseEntity<Image> uploadImage(@RequestParam("file") MultipartFile file,
                                             @PathVariable Long productId) {
        Image image = imageService.uploadImage(file, productId);
        return ResponseEntity.ok(image);
    }

    /**
     * Downloads image binary data by image ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> downloadImage(@PathVariable Long id) {
        byte[] imageData = imageService.downloadImage(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG); // or PNG depending on file type
        return new ResponseEntity<>(imageData, headers, HttpStatus.OK);
    }

    /**
     * Retrieves image metadata filtered by file type.
     *
     * @param fileType MIME type to filter by (e.g., "image/png")
     * @return List of ImageDTOs
     */
    @GetMapping("/filter")
    public ResponseEntity<List<ImageDTO>> getImagesByFileType(@RequestParam String fileType) {
        List<ImageDTO> result = imageService.getImagesByFileType(fileType);
        return ResponseEntity.ok(result);
    }

    // @GetMapping
    // public List<Image> getAll() {
    //     return imageService.getAll();
    // }

    // @GetMapping("/{id}")
    // public Image getById(@PathVariable Long id) {
    //     return imageService.getById(id);
    // }

    // @PostMapping
    // public Image create(@RequestBody Image image) {
    //     return imageService.save(image);
    // }

    // @PutMapping("/{id}")
    // public Image update(@PathVariable Long id, @RequestBody Image image) {
    //     image.setId(id);
    //     return imageService.save(image);
    // }

    // @DeleteMapping("/{id}")
    // public void delete(@PathVariable Long id) {
    //     imageService.delete(id);
    // }
}
