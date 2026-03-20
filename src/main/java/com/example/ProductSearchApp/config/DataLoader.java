package com.example.ProductSearchApp.config;

import com.example.ProductSearchApp.entity.Product;
import com.example.ProductSearchApp.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository repo;

    public DataLoader(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        repo.save(new Product(null, "Laptop", "Electronics", 55000));
        repo.save(new Product(null, "Mobile", "Electronics", 25000));
        repo.save(new Product(null, "Shoes", "Fashion", 3000));
        repo.save(new Product(null, "Watch", "Fashion", 5000));
    }
}