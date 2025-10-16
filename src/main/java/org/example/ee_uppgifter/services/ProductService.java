package org.example.ee_uppgifter.services;

import org.example.ee_uppgifter.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product createProduct(Product product);
    Product findByName(String name);
}
