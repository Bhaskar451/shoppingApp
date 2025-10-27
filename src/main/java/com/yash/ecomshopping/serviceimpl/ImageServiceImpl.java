package com.yash.ecomshopping.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.yash.ecomshopping.dto.ImageDTO;
import com.yash.ecomshopping.model.Image;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.repository.ImageRepository;
import com.yash.ecomshopping.repository.ProductRepository;
import com.yash.ecomshopping.service.ImageService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for managing image uploads, downloads, and metadata filtering.
 */
@Service
public class ImageServiceImpl implements ImageService {

    private static final Logger logger = LoggerFactory.getLogger(ImageServiceImpl.class);

    @Autowired
    private ImageRepository imageRepository;

    @Autowired
    private ProductRepository productRepository;

    public ImageServiceImpl(ImageRepository imageRepository, ProductRepository productRepository) {
        this.imageRepository = imageRepository;
        this.productRepository = productRepository;
    }

    /**
     * Uploads an image and associates it with a product.
     */
    @Override
    public Image uploadImage(MultipartFile file, Long productId) {
        try {
            Optional<Product> productOpt = productRepository.findById(productId);
            if (productOpt.isEmpty()) throw new RuntimeException("Product not found");

            Image image = new Image();
            image.setFileName(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            image.setImageData(file.getBytes());
            image.setProduct(productOpt.get());
            image.setDownloadUrl("/api/images/" + image.getId());

            logger.info("Uploading image '{}' for product ID {}", image.getFileName(), productId);
            return imageRepository.save(image);
        } catch (IOException e) {
            logger.error("Failed to upload image: {}", e.getMessage());
            throw new RuntimeException("Failed to upload image", e);
        }
    }

    /**
     * Downloads image binary data by image ID.
     */
    @Override
    public byte[] downloadImage(Long imageId) {
        Image image = imageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        logger.info("Downloading image ID {}", imageId);
        return image.getImageData();
    }

    // --- Original CRUD methods (commented out) ---
    // public List<Image> getAll() {
    //     return imageRepository.findAll();
    // }

    // public Image getById(Long id) {
    //     return imageRepository.findById(id).orElse(null);
    // }

    // public Image save(Image image) {
    //     return imageRepository.save(image);
    // }

    // public void delete(Long id) {
    //     imageRepository.deleteById(id);
    // }

    /**
     * Business logic:
     * Retrieves all images of a specific file type and returns metadata as DTOs.
     *
     * @param fileType MIME type to filter by (e.g., "image/png")
     * @return List of ImageDTOs
     */
    public List<ImageDTO> getImagesByFileType(String fileType) {
        logger.info("Fetching images with file type: {}", fileType);

        return imageRepository.findAll().stream()
                .filter(image -> image.getFileType() != null && image.getFileType().equalsIgnoreCase(fileType))
                .map(image -> {
                    ImageDTO dto = new ImageDTO();
                    dto.setId(image.getId());
                    dto.setFileName(image.getFileName());
                    dto.setFileType(image.getFileType());
                    dto.setDownloadUrl(image.getDownloadUrl());
                    if (image.getProduct() != null) {
                        dto.setProductId(image.getProduct().getId());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
