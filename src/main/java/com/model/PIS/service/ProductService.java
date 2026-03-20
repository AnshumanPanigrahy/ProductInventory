package com.model.PIS.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.PIS.model.Product;
import com.model.PIS.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product saveProduct(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(Integer id, Product updated) {
        Product p = repo.findById(id).orElseThrow();
        p.setName(updated.getName());
        p.setPrice(updated.getPrice());
        p.setQuantity(updated.getQuantity());
        return repo.save(p);
    }

    public void deleteProduct(Integer id) {
        repo.deleteById(id);
    }
}