package com.example.service;

import com.example.model.Product;

import java.util.List;

//CRUD OPERATION
public interface ProductService {
    boolean addProduct(Product product);
    List<Product> getAll();
    Product getAnyProduct(Long pid);
    boolean updateProduct(Long pid,Product product);
    String deleteProduct(Long pid);

}
