//package com.yash.demotest.model;

//import java.sql.Blob;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.Lob;
//import jakarta.persistence.ManyToOne;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Entity
//public class Image 
//{
//	
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String fileName;
//    private String fileType;
//
//    @Lob
//    private Blob image;
//
//    private String downloadUrl;
//
//    @ManyToOne
//    @JoinColumn(name = "product_id")
//    private Product product;
//}



package com.yash.ecomshopping.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Represents an image associated with a product.
 * Stores metadata and binary data for image handling and retrieval.
 */
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Image {

    // Primary key for the Image entity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the image file (e.g., "product1.jpg")
    private String fileName;

    // MIME type of the image (e.g., "image/jpeg")
    private String fileType;

    // Binary data of the image stored as a large object
    @Lob
    @Column(columnDefinition = "LONGBLOB") // For MySQL; use "BYTEA" for PostgreSQL
    private byte[] imageData;

    // URL for downloading or accessing the image
    private String downloadUrl;

    // Reference to the associated product
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // Getter for ID
    public Long getId() {
        return id;
    }

    // Setter for ID
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for file name
    public String getFileName() {
        return fileName;
    }

    // Setter for file name
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    // Getter for file type
    public String getFileType() {
        return fileType;
    }

    // Setter for file type
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    // Getter for image binary data
    public byte[] getImageData() {
        return imageData;
    }

    // Setter for image binary data
    public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }

    // Getter for download URL
    public String getDownloadUrl() {
        return downloadUrl;
    }

    // Setter for download URL
    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    // Getter for associated product
    public Product getProduct() {
        return product;
    }

    // Setter for associated product
    public void setProduct(Product product) {
        this.product = product;
    }
}
