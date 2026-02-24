package com.example.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.entity.Product;
import com.example.Ecommerce.repository.Productrepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class Productservice {

    private final Productrepository productrepository;

    public Product createProduct(Product product) {
        return productrepository.save(product);
    }

    
    public List<Product> getAllProducts() {
        return productrepository.findAll();
    }

    public Product getProductById(Long id) {
        return productrepository.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        return productrepository.findById(id).map(product -> {
            product.setName(updatedProduct.getName());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());
            product.setQuantity(updatedProduct.getQuantity()); // if you have quantity
            return productrepository.save(product);
        }).orElse(null);
    }

    public void deleteProduct(Long id) {
        productrepository.deleteById(id);
    }
}