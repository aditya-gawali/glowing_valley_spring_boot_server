package com.example.glowing_valley.service;

import com.example.glowing_valley.dto.request.ProductRequest;
import com.example.glowing_valley.dto.request.ProductUpdateRequest;
import com.example.glowing_valley.dto.response.ProductResponse;

import java.util.List;


public interface ProductService {
    ProductResponse addProduct(ProductRequest request);

    ProductResponse getProductById(String id);

    List<ProductResponse> getPopularProduct();

    List<ProductResponse> getAllProducts();

    ProductResponse updateProduct(String id, ProductRequest request);

    void deleteProduct(String id);
}
