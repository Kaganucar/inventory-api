package com.kagan.inventoryapi.service;

import com.kagan.inventoryapi.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAll();
    Product create(Product product);
}
