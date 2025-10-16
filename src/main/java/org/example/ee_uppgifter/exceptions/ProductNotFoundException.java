package org.example.ee_uppgifter.exceptions;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String name) {
        super("Product not found with name: " + name);
    }
}
