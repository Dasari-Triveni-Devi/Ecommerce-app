package com.example.Ecommerce.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.entity.Product;

public interface Productrepository extends JpaRepository<Product, Long> {
    
}
