package org.example.ee_uppgifter.services;

import org.example.ee_uppgifter.exceptions.ProductNotFoundException;
import org.example.ee_uppgifter.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DefaultProductService implements ProductService {

    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("ID: " + id));
    }

    @Override
    public Product createProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    @Override
    public Product findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(name));
    }
}
