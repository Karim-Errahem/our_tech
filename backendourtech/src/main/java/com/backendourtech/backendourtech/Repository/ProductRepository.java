package com.backendourtech.backendourtech.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backendourtech.backendourtech.Model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	List<Product> findByNameContainingIgnoreCase(String name);
}
