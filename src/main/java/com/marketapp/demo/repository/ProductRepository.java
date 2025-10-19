package com.marketapp.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.marketapp.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
