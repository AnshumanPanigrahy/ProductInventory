package com.model.PIS.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.model.PIS.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
