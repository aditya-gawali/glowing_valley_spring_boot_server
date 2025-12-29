package com.example.glowing_valley.repository;

import com.example.glowing_valley.document.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
