package com.kagan.inventoryapi.service.impl;


import com.kagan.inventoryapi.entity.Product;
import com.kagan.inventoryapi.repository.ProductRepository;
import com.kagan.inventoryapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product create(Product product) {
        return productRepository.save(product);
    }
}
