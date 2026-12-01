
package com.shantanu.backend.service;

import com.shantanu.backend.entity.Product;
import com.shantanu.backend.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Create a new product
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Update an existing product
public Optional<Product> updateProduct(Long id, Product updatedProduct) {

    return productRepository.findById(id)
            .map(existingProduct -> {

                existingProduct.setName(updatedProduct.getName());
                existingProduct.setDescription(updatedProduct.getDescription());
                existingProduct.setPrice(updatedProduct.getPrice());
                existingProduct.setStockQuantity(updatedProduct.getStockQuantity());
                existingProduct.setImageUrl(updatedProduct.getImageUrl());
                existingProduct.setCategory(updatedProduct.getCategory());

                return productRepository.save(existingProduct);
            });
}

// Delete a product
public boolean deleteProduct(Long id) {

    if (!productRepository.existsById(id)) {
        return false;
    }

    productRepository.deleteById(id);
    return true;
}
}
