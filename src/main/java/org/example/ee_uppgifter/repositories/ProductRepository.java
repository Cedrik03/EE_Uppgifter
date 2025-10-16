package org.example.ee_uppgifter.repositories;

import org.example.ee_uppgifter.dto.ProductDTO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    private final List<ProductDTO> products = new ArrayList<>();
    private Long nextId = 1L;

    public List<ProductDTO> findAll() {
        return products;
    }

    public Optional<ProductDTO> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Optional<ProductDTO> findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public ProductDTO save(ProductDTO product) {
        if (product.getId() == null) {
            product.setId(nextId++);
            products.add(product);
        } else {
            products.removeIf(p -> p.getId().equals(product.getId()));
            products.add(product);
        }
        return product;
    }

    public void deleteById(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
