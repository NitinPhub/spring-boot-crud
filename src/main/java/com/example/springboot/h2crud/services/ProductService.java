package com.example.springboot.h2crud.services;

import com.example.springboot.h2crud.exceptions.ResourceNotFoundException;
import com.example.springboot.h2crud.models.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id) throws ResourceNotFoundException;
    Product saveProduct(Product product);
    Product updateProduct(Product product);
    void deleteProduct(Long id) throws ResourceNotFoundException;
}
