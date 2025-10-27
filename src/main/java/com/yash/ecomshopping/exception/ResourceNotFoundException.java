package com.yash.ecomshopping.exception;

/**
 * Exception thrown when a requested domain resource cannot be found.
 * <p>
 * Usage example in service layer:
 * throw new ResourceNotFoundException("Product", id);
 * </p>
 * Author: Bhaskar
 */
public class ResourceNotFoundException extends RuntimeException {

    private final String resourceName;
    private final Object resourceId;

    /**
     * Construct exception for a missing resource with a readable message.
     *
     * @param resourceName the type or name of the resource (e.g., "Product")
     * @param resourceId   the identifier used when looking up the resource
     */
    public ResourceNotFoundException(String resourceName, Object resourceId) {
        super(String.format("%s with id %s not found", resourceName, resourceId));
        this.resourceName = resourceName;
        this.resourceId = resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }

    public Object getResourceId() {
        return resourceId;
    }
}