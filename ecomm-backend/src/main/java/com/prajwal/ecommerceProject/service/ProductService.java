package com.prajwal.ecommerceProject.service;

import com.prajwal.ecommerceProject.model.Product;
import com.prajwal.ecommerceProject.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;
    @Autowired
    public ProductService(ProductRepository repo){
        this.repo = repo;
    }

    public List<Product> getProduct() {
        return repo.findAll();
    }

    public void addProduct(Product product) {
        repo.save(product);
    }

    public Optional<Product> getById(int id) {
        return repo.findById(id);
    }

    public void updateProduct(Product product) {
        repo.save(product);
    }

    public void deleteById(int id) {
        repo.deleteById(id);
    }
}
