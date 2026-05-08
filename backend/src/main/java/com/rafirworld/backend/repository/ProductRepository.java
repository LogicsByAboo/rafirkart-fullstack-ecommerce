package com.rafirworld.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rafirworld.backend.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
